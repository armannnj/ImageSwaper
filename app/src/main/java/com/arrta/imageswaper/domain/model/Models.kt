package com.arrta.imageswaper.domain.model

import android.net.Uri

data class PhotoItem(
    val id: Long,
    val uri: Uri,
    val displayName: String,
    val bucketId: String,
    val bucketName: String,
    val dateTakenMillis: Long,
    val sizeBytes: Long,
    val width: Int,
    val height: Int,
    val mimeType: String
)

data class AlbumItem(
    val id: String,
    val name: String,
    val category: AlbumCategory,
    val photoCount: Int,
    val unreviewedCount: Int,
    val totalSizeBytes: Long,
    val coverUri: Uri?,
    val unfinishedSessionId: Long? = null,
    val unfinishedReviewedCount: Int = 0,
    val unfinishedTotalCount: Int = 0
) {
    companion object {
        const val ALL_PHOTOS_ID = "ALL_PHOTOS"
    }

    val hasUnfinishedSession: Boolean
        get() = unfinishedSessionId != null
}

data class ReviewSessionSummary(
    val sessionId: Long,
    val albumId: String,
    val albumName: String,
    val totalCount: Int,
    val reviewedCount: Int,
    val keptCount: Int,
    val queuedDeleteCount: Int,
    val currentIndex: Int,
    val status: SessionStatus,
    val coverUri: Uri?,
    val updatedAt: Long
) {
    val remainingCount: Int
        get() = (totalCount - reviewedCount).coerceAtLeast(0)

    val progressFraction: Float
        get() = if (totalCount <= 0) 0f else (reviewedCount.toFloat() / totalCount.toFloat()).coerceIn(0f, 1f)
}

data class QueuedPhoto(
    val mediaId: Long,
    val uri: Uri,
    val displayName: String,
    val bucketId: String,
    val bucketName: String,
    val sizeBytes: Long,
    val dateTakenMillis: Long,
    val width: Int,
    val height: Int,
    val sessionId: Long?,
    val markedAt: Long
)
