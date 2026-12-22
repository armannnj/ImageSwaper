package com.arrta.imageswaper.ui.review

import android.content.IntentSender
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.arrta.imageswaper.data.media.SystemDeleteAction
import com.arrta.imageswaper.data.repository.PhotoCleanRepository
import com.arrta.imageswaper.domain.model.QueuedPhoto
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

data class PendingFinalConfirmation(
    val targetIds: List<Long>,
    val totalBytes: Long
)

data class ReviewDeletionUiState(
    val queuedPhotos: List<QueuedPhoto> = emptyList(),
    val selectedIds: Set<Long> = emptySet(),
    val previewPhoto: QueuedPhoto? = null,
    val pendingConfirmation: PendingFinalConfirmation? = null,
    val showRestoreAllConfirm: Boolean = false,
    val isDeleting: Boolean = false,
    val freedPhotosCount: Int = 0,
    val freedBytesTotal: Long = 0L
) {
    val totalQueueBytes: Long
        get() = queuedPhotos.sumOf { it.sizeBytes }

    val isMultiSelectActive: Boolean
        get() = selectedIds.isNotEmpty()

    val areAllSelected: Boolean
        get() = queuedPhotos.isNotEmpty() && selectedIds.size == queuedPhotos.size

    val selectedBytes: Long
        get() = queuedPhotos
            .asSequence()
            .filter { it.mediaId in selectedIds }
            .sumOf { it.sizeBytes }
}

sealed interface ReviewFeedback {
    data class RestoredSingle(val displayName: String) : ReviewFeedback
    data class RestoredMultiple(val count: Int) : ReviewFeedback
    data class RestoredAll(val count: Int) : ReviewFeedback
    data object DeletionCancelled : ReviewFeedback
    data class DeletedSuccess(val count: Int, val freedBytes: Long) : ReviewFeedback
    data class CleanedMissing(val count: Int) : ReviewFeedback
    data class DeleteFailed(val failedCount: Int) : ReviewFeedback
    data class RawError(val message: String) : ReviewFeedback
}

sealed interface ReviewDeletionEvent {
    data class LaunchSystemDeletePrompt(val intentSender: IntentSender) : ReviewDeletionEvent
    data class ShowFeedback(val feedback: ReviewFeedback) : ReviewDeletionEvent
}

private data class LocalReviewState(
    val selectedIds: Set<Long> = emptySet(),
    val previewMediaId: Long? = null,
    val pendingConfirmation: PendingFinalConfirmation? = null,
    val showRestoreAllConfirm: Boolean = false,
    val isDeleting: Boolean = false,
    val freedPhotosCount: Int = 0,
    val freedBytesTotal: Long = 0L
)

private data class ActiveSystemBatch(
    val currentBatchIds: List<Long>,
    val remainingIds: List<Long>,
    val sizeById: Map<Long, Long>
)

class ReviewDeletionViewModel(
    private val repository: PhotoCleanRepository
) : ViewModel() {

    private val localState = MutableStateFlow(LocalReviewState())
    private val _events = MutableSharedFlow<ReviewDeletionEvent>(extraBufferCapacity = 4)
    val events: SharedFlow<ReviewDeletionEvent> = _events.asSharedFlow()

    private var activeSystemBatch: ActiveSystemBatch? = null

    val uiState: StateFlow<ReviewDeletionUiState> = combine(
        repository.observeDeletionQueue(),
        localState
    ) { queue, local ->
        val validIds = queue.asSequence().map { it.mediaId }.toHashSet()
        val sanitizedSelection = local.selectedIds.intersect(validIds)
        val preview = local.previewMediaId?.let { id -> queue.firstOrNull { it.mediaId == id } }

        ReviewDeletionUiState(
            queuedPhotos = queue,
            selectedIds = sanitizedSelection,
            previewPhoto = preview,
            pendingConfirmation = local.pendingConfirmation,
            showRestoreAllConfirm = local.showRestoreAllConfirm,
            isDeleting = local.isDeleting,
            freedPhotosCount = local.freedPhotosCount,
            freedBytesTotal = local.freedBytesTotal
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = ReviewDeletionUiState()
    )

    fun togglePhotoSelection(mediaId: Long) {
        localState.update { state ->
            val updated = if (mediaId in state.selectedIds) {
                state.selectedIds - mediaId
            } else {
                state.selectedIds + mediaId
            }
            state.copy(selectedIds = updated)
        }
    }

    fun selectAllOrClear() {
        val currentQueue = uiState.value.queuedPhotos
        if (currentQueue.isEmpty()) return
        localState.update { state ->
            val allIds = currentQueue.map { it.mediaId }.toSet()
            if (state.selectedIds.size == allIds.size) {
                state.copy(selectedIds = emptySet())
            } else {
                state.copy(selectedIds = allIds)
            }
        }
    }

    fun clearSelection() {
        localState.update { it.copy(selectedIds = emptySet()) }
    }

    fun openPhotoPreview(mediaId: Long) {
        localState.update { it.copy(previewMediaId = mediaId) }
    }

    fun closePhotoPreview() {
        localState.update { it.copy(previewMediaId = null) }
    }

    fun restoreSinglePhoto(photo: QueuedPhoto) {
        localState.update {
            it.copy(
                selectedIds = it.selectedIds - photo.mediaId,
                previewMediaId = if (it.previewMediaId == photo.mediaId) null else it.previewMediaId
            )
        }
        viewModelScope.launch {
            repository.restorePhotosFromQueue(listOf(photo.mediaId))
            _events.emit(
                ReviewDeletionEvent.ShowFeedback(ReviewFeedback.RestoredSingle(photo.displayName))
            )
        }
    }

    fun restoreSelectedPhotos() {
        val ids = uiState.value.selectedIds.toList()
        if (ids.isEmpty()) return
        localState.update { it.copy(selectedIds = emptySet()) }
        viewModelScope.launch {
            repository.restorePhotosFromQueue(ids)
            _events.emit(
                ReviewDeletionEvent.ShowFeedback(ReviewFeedback.RestoredMultiple(ids.size))
            )
        }
    }

    fun requestRestoreAll() {
        val count = uiState.value.queuedPhotos.size
        if (count == 0) return
        if (count <= 2) {
            confirmRestoreAll()
        } else {
            localState.update { it.copy(showRestoreAllConfirm = true) }
        }
    }

    fun dismissRestoreAllConfirm() {
        localState.update { it.copy(showRestoreAllConfirm = false) }
    }

    fun confirmRestoreAll() {
        val ids = uiState.value.queuedPhotos.map { it.mediaId }
        localState.update {
            it.copy(
                showRestoreAllConfirm = false,
                selectedIds = emptySet(),
                previewMediaId = null
            )
        }
        if (ids.isEmpty()) return
        viewModelScope.launch {
            repository.restorePhotosFromQueue(ids)
            _events.emit(
                ReviewDeletionEvent.ShowFeedback(ReviewFeedback.RestoredAll(ids.size))
            )
        }
    }

    fun requestPermanentDeleteSelectedOrAll() {
        val state = uiState.value
        val targets = if (state.isMultiSelectActive) {
            state.queuedPhotos.filter { it.mediaId in state.selectedIds }
        } else {
            state.queuedPhotos
        }
        if (targets.isEmpty()) return

        localState.update {
            it.copy(
                pendingConfirmation = PendingFinalConfirmation(
                    targetIds = targets.map { item -> item.mediaId },
                    totalBytes = targets.sumOf { item -> item.sizeBytes }
                )
            )
        }
    }

    fun dismissFinalConfirmation() {
        localState.update { it.copy(pendingConfirmation = null) }
    }

    fun confirmFinalPermanentDeletion() {
        val pending = localState.value.pendingConfirmation ?: return
        val sizeLookup = uiState.value.queuedPhotos.associate { it.mediaId to it.sizeBytes }
        localState.update {
            it.copy(
                pendingConfirmation = null,
                isDeleting = true
            )
        }
        viewModelScope.launch {
            executeDeleteStep(
                targetIds = pending.targetIds,
                sizeById = sizeLookup
            )
        }
    }

    fun onSystemDeletePromptResult(granted: Boolean) {
        val batch = activeSystemBatch
        activeSystemBatch = null
        if (batch == null) {
            localState.update { it.copy(isDeleting = false) }
            return
        }

        if (!granted) {
            localState.update { it.copy(isDeleting = false) }
            viewModelScope.launch {
                _events.emit(ReviewDeletionEvent.ShowFeedback(ReviewFeedback.DeletionCancelled))
            }
            return
        }

        viewModelScope.launch {
            val deletedNow = repository.finalizePostSystemPromptDelete(batch.currentBatchIds)
            val freedNowBytes = deletedNow.sumOf { id -> batch.sizeById[id] ?: 0L }

            localState.update { state ->
                state.copy(
                    selectedIds = state.selectedIds - deletedNow.toSet(),
                    freedPhotosCount = state.freedPhotosCount + deletedNow.size,
                    freedBytesTotal = state.freedBytesTotal + freedNowBytes
                )
            }

            if (batch.remainingIds.isNotEmpty()) {
                executeDeleteStep(
                    targetIds = batch.remainingIds,
                    sizeById = batch.sizeById
                )
            } else {
                localState.update { it.copy(isDeleting = false) }
                if (deletedNow.isNotEmpty()) {
                    _events.emit(
                        ReviewDeletionEvent.ShowFeedback(
                            ReviewFeedback.DeletedSuccess(deletedNow.size, freedNowBytes)
                        )
                    )
                }
            }
        }
    }

    private suspend fun executeDeleteStep(
        targetIds: List<Long>,
        sizeById: Map<Long, Long>
    ) {
        when (val action = repository.prepareOrExecutePermanentDelete(targetIds)) {
            is SystemDeleteAction.LaunchSystemPrompt -> {
                activeSystemBatch = ActiveSystemBatch(
                    currentBatchIds = action.currentBatchIds,
                    remainingIds = action.remainingIds,
                    sizeById = sizeById
                )
                _events.emit(ReviewDeletionEvent.LaunchSystemDeletePrompt(action.intentSender))
            }

            is SystemDeleteAction.Completed -> {
                val allRemoved = (action.deletedIds + action.alreadyMissingIds).distinct()
                if (allRemoved.isNotEmpty()) {
                    repository.onPhotosPermanentlyDeleted(allRemoved)
                }
                val freedBytes = action.deletedIds.sumOf { id -> sizeById[id] ?: 0L }
                localState.update { state ->
                    state.copy(
                        isDeleting = false,
                        selectedIds = state.selectedIds - allRemoved.toSet(),
                        freedPhotosCount = state.freedPhotosCount + action.deletedIds.size,
                        freedBytesTotal = state.freedBytesTotal + freedBytes
                    )
                }
                val feedback = when {
                    action.deletedIds.isNotEmpty() ->
                        ReviewFeedback.DeletedSuccess(action.deletedIds.size, freedBytes)
                    action.alreadyMissingIds.isNotEmpty() ->
                        ReviewFeedback.CleanedMissing(action.alreadyMissingIds.size)
                    else ->
                        ReviewFeedback.DeleteFailed(action.failedCount)
                }
                _events.emit(ReviewDeletionEvent.ShowFeedback(feedback))
            }

            is SystemDeleteAction.Error -> {
                localState.update { it.copy(isDeleting = false) }
                _events.emit(
                    ReviewDeletionEvent.ShowFeedback(ReviewFeedback.RawError(action.message))
                )
            }
        }
    }

    companion object {
        fun factory(repository: PhotoCleanRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return ReviewDeletionViewModel(repository) as T
                }
            }
    }
}
