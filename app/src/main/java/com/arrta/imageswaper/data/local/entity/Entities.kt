package com.arrta.imageswaper.data.local.entity

import android.net.Uri
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.arrta.imageswaper.domain.model.PhotoDecision
import com.arrta.imageswaper.domain.model.PhotoItem
import com.arrta.imageswaper.domain.model.QueuedPhoto
import com.arrta.imageswaper.domain.model.ReviewSessionSummary
import com.arrta.imageswaper.domain.model.SessionStatus

@Entity(
    tableName = "review_sessions",
    indices = [Index(value = ["albumId"]), Index(value = ["status", "updatedAt"])]
)
data class ReviewSessionEntity(
    @PrimaryKey(autoGenerate = true)
    val sessionId: Long = 0L,
    val albumId: String,
    val albumName: String,
    val totalCount: Int,
    val reviewedCount: Int,
    val keptCount: Int,
    val queuedDeleteCount: Int,
    val currentIndex: Int,
    val status: SessionStatus,
    val coverUriString: String?,
    val createdAt: Long,
    val updatedAt: Long
) {
    fun toDomain(): ReviewSessionSummary = ReviewSessionSummary(
        sessionId = sessionId,
        albumId = albumId,
        albumName = albumName,
        totalCount = totalCount,
        reviewedCount = reviewedCount,
        keptCount = keptCount,
        queuedDeleteCount = queuedDeleteCount,
        currentIndex = currentIndex,
        status = status,
        coverUri = coverUriString?.let(Uri::parse),
        updatedAt = updatedAt
    )
}

@Entity(
    tableName = "session_photos",
    primaryKeys = ["sessionId", "mediaId"],
    foreignKeys = [
        ForeignKey(
            entity = ReviewSessionEntity::class,
            parentColumns = ["sessionId"],
            childColumns = ["sessionId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["sessionId", "orderIndex"]),
        Index(value = ["mediaId"])
    ]
)
data class SessionPhotoEntity(
    val sessionId: Long,
    val mediaId: Long,
    val orderIndex: Int,
    val uriString: String,
    val displayName: String,
    val bucketId: String,
    val bucketName: String,
    val sizeBytes: Long,
    val dateTakenMillis: Long,
    val width: Int,
    val height: Int,
    val mimeType: String,
    val decision: PhotoDecision = PhotoDecision.PENDING,
    val decidedAt: Long? = null
) {
    fun toPhotoItem(): PhotoItem = PhotoItem(
        id = mediaId,
        uri = Uri.parse(uriString),
        displayName = displayName,
        bucketId = bucketId,
        bucketName = bucketName,
        dateTakenMillis = dateTakenMillis,
        sizeBytes = sizeBytes,
        width = width,
        height = height,
        mimeType = mimeType
    )
}

@Entity(
    tableName = "deletion_queue",
    indices = [Index(value = ["markedAt"])]
)
data class DeletionQueueEntity(
    @PrimaryKey
    val mediaId: Long,
    val uriString: String,
    val displayName: String,
    val bucketId: String,
    val bucketName: String,
    val sizeBytes: Long,
    val dateTakenMillis: Long,
    val width: Int,
    val height: Int,
    val sessionId: Long?,
    val markedAt: Long
) {
    fun toDomain(): QueuedPhoto = QueuedPhoto(
        mediaId = mediaId,
        uri = Uri.parse(uriString),
        displayName = displayName,
        bucketId = bucketId,
        bucketName = bucketName,
        sizeBytes = sizeBytes,
        dateTakenMillis = dateTakenMillis,
        width = width,
        height = height,
        sessionId = sessionId,
        markedAt = markedAt
    )
}

@Entity(tableName = "reviewed_photos")
data class ReviewedPhotoEntity(
    @PrimaryKey
    val mediaId: Long,
    val decision: PhotoDecision,
    val updatedAt: Long
)
