package com.arrta.imageswaper.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.arrta.imageswaper.data.repository.PhotoCleanRepository
import com.arrta.imageswaper.domain.model.AlbumCategory
import com.arrta.imageswaper.domain.model.AlbumItem
import com.arrta.imageswaper.domain.model.QueuedPhoto
import com.arrta.imageswaper.domain.model.ReviewSessionSummary
import com.arrta.imageswaper.domain.model.StorageAccessState
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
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

data class HomeUiState(
    val accessState: StorageAccessState = StorageAccessState.DENIED,
    val isLoading: Boolean = false,
    val allPhotosAlbum: AlbumItem? = null,
    val albums: List<AlbumItem> = emptyList(),
    val selectedCategoryFilter: AlbumCategory? = null,
    val searchQuery: String = "",
    val unreviewedOnlyMode: Boolean = true,
    val unfinishedSessions: List<ReviewSessionSummary> = emptyList(),
    val queuedPhotos: List<QueuedPhoto> = emptyList(),
    val promptResumeAlbum: AlbumItem? = null
) {
    val queuedCount: Int
        get() = queuedPhotos.size

    val queuedSizeBytes: Long
        get() = queuedPhotos.sumOf { it.sizeBytes }

    val filteredAlbums: List<AlbumItem>
        get() = albums.filter { album ->
            val matchesCategory = selectedCategoryFilter == null || album.category == selectedCategoryFilter
            val matchesQuery = searchQuery.isBlank() ||
                album.name.contains(searchQuery.trim(), ignoreCase = true)
            matchesCategory && matchesQuery
        }
}

sealed interface HomeFeedback {
    data class NoPhotosInAlbum(val albumId: String, val albumName: String) : HomeFeedback
    data class NoPhotosToReview(val albumId: String, val albumName: String) : HomeFeedback
    data object SessionNoRemaining : HomeFeedback
}

sealed interface HomeEvent {
    data class NavigateToSwipe(val sessionId: Long) : HomeEvent
    data class ShowFeedback(val feedback: HomeFeedback) : HomeEvent
}

private data class GallerySnapshot(
    val accessState: StorageAccessState = StorageAccessState.DENIED,
    val isLoading: Boolean = false,
    val allPhotosAlbum: AlbumItem? = null,
    val albums: List<AlbumItem> = emptyList(),
    val selectedCategoryFilter: AlbumCategory? = null,
    val searchQuery: String = "",
    val unreviewedOnlyMode: Boolean = true,
    val promptResumeAlbum: AlbumItem? = null
)

class HomeViewModel(
    private val repository: PhotoCleanRepository
) : ViewModel() {

    private val localState = MutableStateFlow(GallerySnapshot())
    private val _events = MutableSharedFlow<HomeEvent>(extraBufferCapacity = 4)
    val events: SharedFlow<HomeEvent> = _events.asSharedFlow()

    private var refreshJob: Job? = null

    val uiState: StateFlow<HomeUiState> = combine(
        localState,
        repository.observeUnfinishedSessions(),
        repository.observeDeletionQueue()
    ) { snapshot, unfinished, queue ->
        HomeUiState(
            accessState = snapshot.accessState,
            isLoading = snapshot.isLoading,
            allPhotosAlbum = snapshot.allPhotosAlbum,
            albums = snapshot.albums,
            selectedCategoryFilter = snapshot.selectedCategoryFilter,
            searchQuery = snapshot.searchQuery,
            unreviewedOnlyMode = snapshot.unreviewedOnlyMode,
            unfinishedSessions = unfinished,
            queuedPhotos = queue,
            promptResumeAlbum = snapshot.promptResumeAlbum
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = HomeUiState()
    )

    init {
        viewModelScope.launch {
            repository.observeMediaStoreChanges().collect {
                if (localState.value.accessState.canReadPhotos) {
                    delay(350)
                    refreshGallery(showSpinner = false)
                }
            }
        }
    }

    fun onAccessStateUpdated(newAccessState: StorageAccessState) {
        val previous = localState.value.accessState
        localState.update { it.copy(accessState = newAccessState) }
        if (newAccessState.canReadPhotos) {
            refreshGallery(showSpinner = previous != newAccessState || localState.value.allPhotosAlbum == null)
        } else {
            localState.update {
                it.copy(
                    isLoading = false,
                    allPhotosAlbum = null,
                    albums = emptyList()
                )
            }
        }
    }

    fun refreshGallery(showSpinner: Boolean = true) {
        val access = localState.value.accessState
        if (!access.canReadPhotos) return

        refreshJob?.cancel()
        refreshJob = viewModelScope.launch {
            if (showSpinner) {
                localState.update { it.copy(isLoading = true) }
            }
            val overview = repository.loadGalleryOverview(access)
            localState.update {
                it.copy(
                    isLoading = false,
                    allPhotosAlbum = overview.allPhotosAlbum,
                    albums = overview.albums
                )
            }
        }
    }

    fun onCategoryFilterSelected(category: AlbumCategory?) {
        localState.update { current ->
            val next = if (current.selectedCategoryFilter == category) null else category
            current.copy(selectedCategoryFilter = next)
        }
    }

    fun onSearchQueryChanged(query: String) {
        localState.update { it.copy(searchQuery = query) }
    }

    fun onToggleUnreviewedOnly() {
        localState.update { it.copy(unreviewedOnlyMode = !it.unreviewedOnlyMode) }
    }

    fun onAlbumClicked(album: AlbumItem) {
        if (album.photoCount <= 0) {
            _events.tryEmit(
                HomeEvent.ShowFeedback(HomeFeedback.NoPhotosInAlbum(album.id, album.name))
            )
            return
        }
        viewModelScope.launch {
            val existingSession = repository.getUnfinishedSessionForAlbum(album.id)
            if (existingSession != null) {
                localState.update {
                    it.copy(
                        promptResumeAlbum = album.copy(
                            unfinishedSessionId = existingSession.sessionId,
                            unfinishedReviewedCount = existingSession.reviewedCount,
                            unfinishedTotalCount = existingSession.totalCount
                        )
                    )
                }
            } else {
                startFreshSession(album)
            }
        }
    }

    fun dismissResumePrompt() {
        localState.update { it.copy(promptResumeAlbum = null) }
    }

    fun startFreshSession(album: AlbumItem) {
        localState.update { it.copy(promptResumeAlbum = null) }
        viewModelScope.launch {
            val sessionId = repository.startNewSession(
                albumId = album.id,
                albumName = album.name,
                unreviewedOnly = localState.value.unreviewedOnlyMode
            )
            if (sessionId != null) {
                _events.emit(HomeEvent.NavigateToSwipe(sessionId))
            } else {
                _events.emit(
                    HomeEvent.ShowFeedback(HomeFeedback.NoPhotosToReview(album.id, album.name))
                )
            }
        }
    }

    fun resumeSession(sessionId: Long) {
        localState.update { it.copy(promptResumeAlbum = null) }
        viewModelScope.launch {
            val ready = repository.prepareResumeSession(sessionId)
            if (ready) {
                _events.emit(HomeEvent.NavigateToSwipe(sessionId))
            } else {
                _events.emit(HomeEvent.ShowFeedback(HomeFeedback.SessionNoRemaining))
                refreshGallery(showSpinner = false)
            }
        }
    }

    fun discardUnfinishedSession(sessionId: Long) {
        viewModelScope.launch {
            repository.discardUnfinishedSession(sessionId)
            refreshGallery(showSpinner = false)
        }
    }

    companion object {
        fun factory(repository: PhotoCleanRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return HomeViewModel(repository) as T
                }
            }
    }
}
