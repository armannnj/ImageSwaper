package com.arrta.imageswaper.data.repository

import androidx.room.withTransaction
import com.arrta.imageswaper.data.local.AppDatabase
import com.arrta.imageswaper.data.local.entity.DeletionQueueEntity
import com.arrta.imageswaper.data.local.entity.ReviewSessionEntity
import com.arrta.imageswaper.data.local.entity.ReviewedPhotoEntity
import com.arrta.imageswaper.data.local.entity.SessionPhotoEntity
import com.arrta.imageswaper.data.media.AlbumCategorizer
import com.arrta.imageswaper.data.media.MediaStoreDataSource
import com.arrta.imageswaper.data.media.SystemDeleteAction
import com.arrta.imageswaper.domain.model.AlbumCategory
import com.arrta.imageswaper.domain.model.AlbumItem
import com.arrta.imageswaper.domain.model.PhotoDecision
import com.arrta.imageswaper.domain.model.PhotoItem
import com.arrta.imageswaper.domain.model.QueuedPhoto
import com.arrta.imageswaper.domain.model.ReviewSessionSummary
import com.arrta.imageswaper.domain.model.SessionStatus
import com.arrta.imageswaper.domain.model.StorageAccessState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

data class GalleryOverview(
    val allPhotosAlbum: AlbumItem,
    val albums: List<AlbumItem>,
    val totalPhotosCount: Int,
    val totalStorageBytes: Long
)

data class UndoneSwipe(
    val photo: PhotoItem,
    val previousDecision: PhotoDecision
)

class PhotoCleanRepository(
    private val database: AppDatabase,
    private val mediaStoreDataSource: MediaStoreDataSource
) {
    private val sessionDao = database.sessionDao()
    private val deletionQueueDao = database.deletionQueueDao()

    fun observeMediaStoreChanges(): Flow<Unit> = mediaStoreDataSource.observeMediaStoreChanges()

    fun observeUnfinishedSessions(): Flow<List<ReviewSessionSummary>> =
        sessionDao.observeUnfinishedSessions().map { list -> list.map { it.toDomain() } }

    fun observeDeletionQueue(): Flow<List<QueuedPhoto>> =
        deletionQueueDao.observeDeletionQueue().map { list -> list.map { it.toDomain() } }

    fun observeSessionSummary(sessionId: Long): Flow<ReviewSessionSummary?> =
        sessionDao.observeSessionById(sessionId).map { it?.toDomain() }

    fun observeSessionPhotos(sessionId: Long): Flow<List<SessionPhotoEntity>> =
        sessionDao.observeSessionPhotos(sessionId)

    fun observePendingPhotos(sessionId: Long, limit: Int): Flow<List<SessionPhotoEntity>> =
        sessionDao.observePendingPhotos(sessionId, limit)

    fun observeSessionQueuedBytes(sessionId: Long): Flow<Long> =
        sessionDao.observeQueuedBytes(sessionId)

    suspend fun peekLastDecision(sessionId: Long): UndoneSwipe? =
        sessionDao.getLastDecidedPhoto(sessionId)?.let { UndoneSwipe(it.toPhotoItem(), it.decision) }

    suspend fun loadGalleryOverview(accessState: StorageAccessState): GalleryOverview {
        val rawPhotos = mediaStoreDataSource.queryAllPhotos()
        val mediaIdSet = rawPhotos.asSequence().map { it.item.id }.toHashSet()

        // When full storage access is active, prune any externally deleted photos from our queue.
        if (accessState == StorageAccessState.FULL && rawPhotos.isNotEmpty()) {
            val queued = deletionQueueDao.getAllQueuedPhotos()
            val externallyRemoved = queued.map { it.mediaId }.filterNot { it in mediaIdSet }
            if (externallyRemoved.isNotEmpty()) {
                onPhotosPermanentlyDeleted(externallyRemoved)
            }
        }

        val reviewedSet = deletionQueueDao.getReviewedPhotos()
            .asSequence()
            .map { it.mediaId }
            .toHashSet()
        val queuedSet = deletionQueueDao.getAllQueuedPhotos()
            .asSequence()
            .map { it.mediaId }
            .toHashSet()
        val handledIds = reviewedSet + queuedSet

        val openSessionsByAlbum = sessionDao.getAllOpenSessions()
            .filter { it.reviewedCount < it.totalCount && it.totalCount > 0 }
            .groupBy { it.albumId }
            .mapValues { (_, sessions) -> sessions.maxByOrNull { it.updatedAt } }

        val totalBytes = rawPhotos.sumOf { it.item.sizeBytes }
        val totalUnreviewed = rawPhotos.count { it.item.id !in handledIds }
        val allOpenSession = openSessionsByAlbum[AlbumItem.ALL_PHOTOS_ID]

        val allPhotosAlbum = AlbumItem(
            id = AlbumItem.ALL_PHOTOS_ID,
            name = "All Photos",
            category = AlbumCategory.ALL_PHOTOS,
            photoCount = rawPhotos.size,
            unreviewedCount = totalUnreviewed,
            totalSizeBytes = totalBytes,
            coverUri = rawPhotos.firstOrNull()?.item?.uri,
            unfinishedSessionId = allOpenSession?.sessionId,
            unfinishedReviewedCount = allOpenSession?.reviewedCount ?: 0,
            unfinishedTotalCount = allOpenSession?.totalCount ?: 0
        )

        val albums = rawPhotos
            .groupBy { it.item.bucketId }
            .map { (bucketId, bucketPhotos) ->
                val sample = bucketPhotos.first()
                val category = AlbumCategorizer.categorize(
                    sample.item.bucketName,
                    sample.relativePath
                )
                val openSession = openSessionsByAlbum[bucketId]
                AlbumItem(
                    id = bucketId,
                    name = sample.item.bucketName,
                    category = category,
                    photoCount = bucketPhotos.size,
                    unreviewedCount = bucketPhotos.count { it.item.id !in handledIds },
                    totalSizeBytes = bucketPhotos.sumOf { it.item.sizeBytes },
                    coverUri = sample.item.uri,
                    unfinishedSessionId = openSession?.sessionId,
                    unfinishedReviewedCount = openSession?.reviewedCount ?: 0,
                    unfinishedTotalCount = openSession?.totalCount ?: 0
                )
            }
            .sortedWith(
                compareBy<AlbumItem> { it.category.sortPriority }
                    .thenByDescending { it.photoCount }
                    .thenBy { it.name.lowercase() }
            )

        return GalleryOverview(
            allPhotosAlbum = allPhotosAlbum,
            albums = albums,
            totalPhotosCount = rawPhotos.size,
            totalStorageBytes = totalBytes
        )
    }

    suspend fun getUnfinishedSessionForAlbum(albumId: String): ReviewSessionSummary? =
        sessionDao.getUnfinishedSessionForAlbum(albumId)?.toDomain()

    suspend fun startNewSession(
        albumId: String,
        albumName: String,
        unreviewedOnly: Boolean
    ): Long? {
        val rawPhotos = mediaStoreDataSource.queryAllPhotos()
        val albumPhotos = if (albumId == AlbumItem.ALL_PHOTOS_ID) {
            rawPhotos.map { it.item }
        } else {
            rawPhotos.asSequence()
                .filter { it.item.bucketId == albumId }
                .map { it.item }
                .toList()
        }

        if (albumPhotos.isEmpty()) return null

        val queuedIds = deletionQueueDao.getAllQueuedPhotos().map { it.mediaId }.toHashSet()
        val reviewedIds = deletionQueueDao.getReviewedPhotos().map { it.mediaId }.toHashSet()

        val targetPhotos = if (unreviewedOnly) {
            val strictlyUnreviewed = albumPhotos.filter { it.id !in reviewedIds && it.id !in queuedIds }
            strictlyUnreviewed.ifEmpty {
                albumPhotos.filter { it.id !in queuedIds }.ifEmpty { albumPhotos }
            }
        } else {
            albumPhotos.filter { it.id !in queuedIds }.ifEmpty { albumPhotos }
        }

        if (targetPhotos.isEmpty()) return null

        val now = System.currentTimeMillis()
        return database.withTransaction {
            sessionDao.deleteUnfinishedSessionsForAlbum(albumId)

            val sessionId = sessionDao.insertSession(
                ReviewSessionEntity(
                    albumId = albumId,
                    albumName = albumName,
                    totalCount = targetPhotos.size,
                    reviewedCount = 0,
                    keptCount = 0,
                    queuedDeleteCount = 0,
                    currentIndex = 0,
                    status = SessionStatus.ACTIVE,
                    coverUriString = targetPhotos.first().uri.toString(),
                    createdAt = now,
                    updatedAt = now
                )
            )

            val entities = targetPhotos.mapIndexed { index, item ->
                SessionPhotoEntity(
                    sessionId = sessionId,
                    mediaId = item.id,
                    orderIndex = index,
                    uriString = item.uri.toString(),
                    displayName = item.displayName,
                    bucketId = item.bucketId,
                    bucketName = item.bucketName,
                    sizeBytes = item.sizeBytes,
                    dateTakenMillis = item.dateTakenMillis,
                    width = item.width,
                    height = item.height,
                    mimeType = item.mimeType,
                    decision = PhotoDecision.PENDING,
                    decidedAt = null
                )
            }
            entities.chunked(500).forEach { chunk ->
                sessionDao.insertSessionPhotos(chunk)
            }
            sessionId
        }
    }

    suspend fun prepareResumeSession(sessionId: Long): Boolean {
        val session = sessionDao.getSessionById(sessionId) ?: return false
        val photos = sessionDao.getSessionPhotos(sessionId)
        if (photos.isEmpty()) {
            sessionDao.deleteSession(sessionId)
            return false
        }

        val existingIds = mediaStoreDataSource.queryExistingIds(photos.map { it.mediaId })
        val missingIds = photos.map { it.mediaId }.filterNot { it in existingIds }

        return database.withTransaction {
            if (missingIds.isNotEmpty()) {
                missingIds.chunked(400).forEach { chunk ->
                    sessionDao.deletePhotosFromAllSessions(chunk)
                    deletionQueueDao.deleteFromQueue(chunk)
                    deletionQueueDao.deleteReviewedPhotos(chunk)
                }
            }
            val updated = recalculateSessionSummaryInternal(
                sessionId = session.sessionId,
                preferStatusIfIncomplete = SessionStatus.ACTIVE
            )
            updated != null && updated.status != SessionStatus.COMPLETED && updated.totalCount > 0
        }
    }

    suspend fun recordSwipeDecision(
        sessionId: Long,
        photo: PhotoItem,
        decision: PhotoDecision
    ) {
        if (decision == PhotoDecision.PENDING) return
        val now = System.currentTimeMillis()

        database.withTransaction {
            sessionDao.updatePhotoDecision(
                sessionId = sessionId,
                mediaId = photo.id,
                decision = decision,
                decidedAt = now
            )
            deletionQueueDao.upsertReviewedPhoto(
                ReviewedPhotoEntity(
                    mediaId = photo.id,
                    decision = decision,
                    updatedAt = now
                )
            )
            if (decision == PhotoDecision.DELETE) {
                deletionQueueDao.upsertQueuedPhoto(
                    DeletionQueueEntity(
                        mediaId = photo.id,
                        uriString = photo.uri.toString(),
                        displayName = photo.displayName,
                        bucketId = photo.bucketId,
                        bucketName = photo.bucketName,
                        sizeBytes = photo.sizeBytes,
                        dateTakenMillis = photo.dateTakenMillis,
                        width = photo.width,
                        height = photo.height,
                        sessionId = sessionId,
                        markedAt = now
                    )
                )
            } else {
                deletionQueueDao.deleteFromQueue(listOf(photo.id))
            }

            recalculateSessionSummaryInternal(
                sessionId = sessionId,
                preferStatusIfIncomplete = SessionStatus.ACTIVE
            )
        }
    }

    suspend fun undoLastSwipe(sessionId: Long): UndoneSwipe? {
        return database.withTransaction {
            val lastDecided = sessionDao.getLastDecidedPhoto(sessionId) ?: return@withTransaction null
            val previousDecision = lastDecided.decision

            sessionDao.updatePhotoDecision(
                sessionId = sessionId,
                mediaId = lastDecided.mediaId,
                decision = PhotoDecision.PENDING,
                decidedAt = null
            )
            deletionQueueDao.deleteReviewedPhotos(listOf(lastDecided.mediaId))
            if (previousDecision == PhotoDecision.DELETE) {
                deletionQueueDao.deleteFromQueue(listOf(lastDecided.mediaId))
            }

            recalculateSessionSummaryInternal(
                sessionId = sessionId,
                preferStatusIfIncomplete = SessionStatus.ACTIVE
            )

            UndoneSwipe(
                photo = lastDecided.toPhotoItem(),
                previousDecision = previousDecision
            )
        }
    }

    suspend fun pauseAndSaveSession(sessionId: Long) {
        database.withTransaction {
            recalculateSessionSummaryInternal(
                sessionId = sessionId,
                preferStatusIfIncomplete = SessionStatus.PAUSED
            )
        }
    }

    suspend fun discardUnfinishedSession(sessionId: Long) {
        sessionDao.deleteSession(sessionId)
    }

    suspend fun restorePhotosFromQueue(mediaIds: List<Long>) {
        if (mediaIds.isEmpty()) return
        val now = System.currentTimeMillis()
        database.withTransaction {
            val affectedSessionIds = HashSet<Long>()
            mediaIds.chunked(400).forEach { chunk ->
                affectedSessionIds.addAll(sessionDao.getSessionIdsContainingMedia(chunk))
                deletionQueueDao.deleteFromQueue(chunk)
                deletionQueueDao.upsertReviewedPhotos(
                    chunk.map { id ->
                        ReviewedPhotoEntity(
                            mediaId = id,
                            decision = PhotoDecision.KEEP,
                            updatedAt = now
                        )
                    }
                )
                sessionDao.updateDecisionAcrossSessions(
                    mediaIds = chunk,
                    oldDecision = PhotoDecision.DELETE,
                    newDecision = PhotoDecision.KEEP
                )
            }
            affectedSessionIds.forEach { sid ->
                val existing = sessionDao.getSessionById(sid)
                if (existing != null) {
                    val keepIncompleteStatus = if (existing.status == SessionStatus.ACTIVE) {
                        SessionStatus.ACTIVE
                    } else {
                        SessionStatus.PAUSED
                    }
                    recalculateSessionSummaryInternal(sid, keepIncompleteStatus)
                }
            }
        }
    }

    suspend fun prepareOrExecutePermanentDelete(mediaIds: List<Long>): SystemDeleteAction =
        mediaStoreDataSource.prepareOrExecuteDelete(mediaIds)

    suspend fun finalizePostSystemPromptDelete(batchIds: List<Long>): List<Long> {
        val confirmedDeleted = mediaStoreDataSource.finalizePostSystemPrompt(batchIds)
        if (confirmedDeleted.isNotEmpty()) {
            onPhotosPermanentlyDeleted(confirmedDeleted)
        }
        return confirmedDeleted
    }

    suspend fun onPhotosPermanentlyDeleted(mediaIds: List<Long>) {
        if (mediaIds.isEmpty()) return
        database.withTransaction {
            val affectedSessionIds = HashSet<Long>()
            mediaIds.chunked(400).forEach { chunk ->
                affectedSessionIds.addAll(sessionDao.getSessionIdsContainingMedia(chunk))
                deletionQueueDao.deleteFromQueue(chunk)
                deletionQueueDao.deleteReviewedPhotos(chunk)
                sessionDao.deletePhotosFromAllSessions(chunk)
            }
            affectedSessionIds.forEach { sid ->
                val existing = sessionDao.getSessionById(sid)
                if (existing != null) {
                    val incompleteStatus = if (existing.status == SessionStatus.ACTIVE) {
                        SessionStatus.ACTIVE
                    } else {
                        SessionStatus.PAUSED
                    }
                    recalculateSessionSummaryInternal(sid, incompleteStatus)
                }
            }
        }
    }

    private suspend fun recalculateSessionSummaryInternal(
        sessionId: Long,
        preferStatusIfIncomplete: SessionStatus
    ): ReviewSessionEntity? {
        val currentSession = sessionDao.getSessionById(sessionId) ?: return null
        // Count queries instead of loading every row: O(1) memory per swipe.
        val total = sessionDao.countPhotos(sessionId)
        if (total == 0) {
            sessionDao.deleteSession(sessionId)
            return null
        }

        val kept = sessionDao.countByDecision(sessionId, PhotoDecision.KEEP)
        val deleted = sessionDao.countByDecision(sessionId, PhotoDecision.DELETE)
        val firstPending = sessionDao.getFirstPending(sessionId)

        val reviewed = kept + deleted
        val isComplete = reviewed >= total || firstPending == null
        val nextStatus = if (isComplete) SessionStatus.COMPLETED else preferStatusIfIncomplete
        val currentIdx = firstPending?.orderIndex ?: total
        val cover = firstPending?.uriString ?: currentSession.coverUriString
        val now = System.currentTimeMillis()

        sessionDao.updateSessionSummary(
            sessionId = sessionId,
            totalCount = total,
            reviewedCount = reviewed,
            keptCount = kept,
            queuedDeleteCount = deleted,
            currentIndex = currentIdx,
            status = nextStatus,
            coverUriString = cover,
            updatedAt = now
        )

        return currentSession.copy(
            totalCount = total,
            reviewedCount = reviewed,
            keptCount = kept,
            queuedDeleteCount = deleted,
            currentIndex = currentIdx,
            status = nextStatus,
            coverUriString = cover,
            updatedAt = now
        )
    }
}
