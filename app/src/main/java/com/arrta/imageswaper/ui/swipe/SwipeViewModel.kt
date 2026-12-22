package com.arrta.imageswaper.ui.swipe

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.arrta.imageswaper.data.repository.PhotoCleanRepository
import com.arrta.imageswaper.domain.model.PhotoDecision
import com.arrta.imageswaper.domain.model.PhotoItem
import com.arrta.imageswaper.domain.model.ReviewSessionSummary
import com.arrta.imageswaper.domain.model.SessionStatus
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

data class SwipeUiState(
    val isLoading: Boolean = true,
    val session: ReviewSessionSummary? = null,
    val currentPhoto: PhotoItem? = null,
    val nextPhoto: PhotoItem? = null,
    val upcomingPhotos: List<PhotoItem> = emptyList(),
    val canUndo: Boolean = false,
    val sessionQueuedBytes: Long = 0L,
    val globalQueuedCount: Int = 0,
    val globalQueuedBytes: Long = 0L,
    val undoEntryDirection: PhotoDecision? = null,
    val showEndSessionDialog: Boolean = false
) {
    val isSessionCompleted: Boolean
        get() = !isLoading && session != null &&
            (session.status == SessionStatus.COMPLETED ||
                (session.totalCount > 0 && currentPhoto == null && session.reviewedCount >= session.totalCount))

    val currentPhotoNumber: Int
        get() {
            val total = session?.totalCount ?: 0
            val reviewed = session?.reviewedCount ?: 0
            return if (total == 0) 0 else (reviewed + 1).coerceAtMost(total)
        }
}

sealed interface SwipeEvent {
    data object NavigateHome : SwipeEvent
    data object NavigateToReviewQueue : SwipeEvent
}

private data class TransientSwipeUi(
    val undoEntryDirection: PhotoDecision? = null,
    val showEndSessionDialog: Boolean = false,
    /** Photos swiped but whose DB write may not have been observed yet (optimistic UI). */
    val hiddenIds: Set<Long> = emptySet()
)

private const val PENDING_WINDOW = 8

class SwipeViewModel(
    private val sessionId: Long,
    private val repository: PhotoCleanRepository
) : ViewModel() {

    private val transientState = MutableStateFlow(TransientSwipeUi())
    private val _events = MutableSharedFlow<SwipeEvent>(extraBufferCapacity = 4)
    val events: SharedFlow<SwipeEvent> = _events.asSharedFlow()

    /** Serializes every write so rapid swipes / undo can never interleave. */
    private val writeMutex = Mutex()

    val uiState: StateFlow<SwipeUiState> = combine(
        repository.observeSessionSummary(sessionId),
        repository.observePendingPhotos(sessionId, PENDING_WINDOW),
        repository.observeSessionQueuedBytes(sessionId),
        repository.observeDeletionQueue(),
        transientState
    ) { summary, pendingEntities, queuedBytes, globalQueue, transient ->
        val visible = pendingEntities
            .asSequence()
            .filter { it.mediaId !in transient.hiddenIds }
            .take(4)
            .map { it.toPhotoItem() }
            .toList()

        SwipeUiState(
            isLoading = summary == null,
            session = summary,
            currentPhoto = visible.firstOrNull(),
            nextPhoto = visible.getOrNull(1),
            upcomingPhotos = visible.drop(1),
            canUndo = (summary?.reviewedCount ?: 0) > 0,
            sessionQueuedBytes = queuedBytes,
            globalQueuedCount = globalQueue.size,
            globalQueuedBytes = globalQueue.sumOf { it.sizeBytes },
            undoEntryDirection = transient.undoEntryDirection,
            showEndSessionDialog = transient.showEndSessionDialog
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = SwipeUiState()
    )

    fun onDecisionCommitted(photo: PhotoItem, decision: PhotoDecision) {
        // Hide immediately so the next card is promoted without waiting for Room.
        transientState.update { it.copy(hiddenIds = it.hiddenIds + photo.id) }
        viewModelScope.launch {
            writeMutex.withLock {
                runCatching {
                    repository.recordSwipeDecision(
                        sessionId = sessionId,
                        photo = photo,
                        decision = decision
                    )
                }.onFailure {
                    // Write failed: bring the photo back so nothing is silently lost.
                    transientState.update { s -> s.copy(hiddenIds = s.hiddenIds - photo.id) }
                }
            }
        }
    }

    fun onUndoClicked() {
        viewModelScope.launch {
            writeMutex.withLock {
                val last = repository.peekLastDecision(sessionId) ?: return@withLock
                // Publish direction + keep hidden *before* the DB flips the photo to PENDING,
                // so the card always appears with its fly-back animation.
                transientState.update {
                    it.copy(
                        undoEntryDirection = last.previousDecision,
                        hiddenIds = it.hiddenIds + last.photo.id
                    )
                }
                val undone = repository.undoLastSwipe(sessionId)
                if (undone != null) {
                    transientState.update { it.copy(hiddenIds = it.hiddenIds - undone.photo.id) }
                } else {
                    transientState.update {
                        it.copy(
                            undoEntryDirection = null,
                            hiddenIds = it.hiddenIds - last.photo.id
                        )
                    }
                }
            }
        }
    }

    fun onUndoEntryConsumed() {
        transientState.update { it.copy(undoEntryDirection = null) }
    }

    fun onEndSessionClicked() {
        viewModelScope.launch {
            writeMutex.withLock { repository.pauseAndSaveSession(sessionId) }
            if (uiState.value.globalQueuedCount > 0) {
                transientState.update { it.copy(showEndSessionDialog = true) }
            } else {
                _events.emit(SwipeEvent.NavigateHome)
            }
        }
    }

    fun dismissEndSessionDialog() {
        transientState.update { it.copy(showEndSessionDialog = false) }
    }

    fun onSaveAndReturnHome() {
        transientState.update { it.copy(showEndSessionDialog = false) }
        viewModelScope.launch {
            writeMutex.withLock { repository.pauseAndSaveSession(sessionId) }
            _events.emit(SwipeEvent.NavigateHome)
        }
    }

    fun onSaveAndOpenDeletionList() {
        transientState.update { it.copy(showEndSessionDialog = false) }
        viewModelScope.launch {
            writeMutex.withLock { repository.pauseAndSaveSession(sessionId) }
            _events.emit(SwipeEvent.NavigateToReviewQueue)
        }
    }

    companion object {
        fun factory(
            sessionId: Long,
            repository: PhotoCleanRepository
        ): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return SwipeViewModel(sessionId, repository) as T
            }
        }
    }
}
