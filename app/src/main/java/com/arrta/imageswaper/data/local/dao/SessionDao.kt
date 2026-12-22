package com.arrta.imageswaper.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.arrta.imageswaper.data.local.entity.ReviewSessionEntity
import com.arrta.imageswaper.data.local.entity.SessionPhotoEntity
import com.arrta.imageswaper.domain.model.PhotoDecision
import com.arrta.imageswaper.domain.model.SessionStatus
import kotlinx.coroutines.flow.Flow

@Dao
interface SessionDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSession(session: ReviewSessionEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSessionPhotos(photos: List<SessionPhotoEntity>)

    @Query("SELECT * FROM review_sessions WHERE sessionId = :sessionId LIMIT 1")
    fun observeSessionById(sessionId: Long): Flow<ReviewSessionEntity?>

    @Query("SELECT * FROM review_sessions WHERE sessionId = :sessionId LIMIT 1")
    suspend fun getSessionById(sessionId: Long): ReviewSessionEntity?

    @Query("SELECT * FROM session_photos WHERE sessionId = :sessionId ORDER BY orderIndex ASC")
    fun observeSessionPhotos(sessionId: Long): Flow<List<SessionPhotoEntity>>

    @Query("SELECT * FROM session_photos WHERE sessionId = :sessionId ORDER BY orderIndex ASC")
    suspend fun getSessionPhotos(sessionId: Long): List<SessionPhotoEntity>

    @Query(
        """
        SELECT * FROM review_sessions
        WHERE status IN ('ACTIVE', 'PAUSED')
          AND reviewedCount < totalCount
          AND totalCount > 0
        ORDER BY updatedAt DESC
        """
    )
    fun observeUnfinishedSessions(): Flow<List<ReviewSessionEntity>>

    @Query(
        """
        SELECT * FROM review_sessions
        WHERE albumId = :albumId
          AND status IN ('ACTIVE', 'PAUSED')
          AND reviewedCount < totalCount
          AND totalCount > 0
        ORDER BY updatedAt DESC
        LIMIT 1
        """
    )
    suspend fun getUnfinishedSessionForAlbum(albumId: String): ReviewSessionEntity?

    @Query("SELECT * FROM review_sessions WHERE status IN ('ACTIVE', 'PAUSED')")
    suspend fun getAllOpenSessions(): List<ReviewSessionEntity>

    @Query(
        """
        UPDATE session_photos
        SET decision = :decision, decidedAt = :decidedAt
        WHERE sessionId = :sessionId AND mediaId = :mediaId
        """
    )
    suspend fun updatePhotoDecision(
        sessionId: Long,
        mediaId: Long,
        decision: PhotoDecision,
        decidedAt: Long?
    )

    @Query(
        """
        SELECT * FROM session_photos
        WHERE sessionId = :sessionId AND decision != 'PENDING'
        ORDER BY decidedAt DESC, orderIndex DESC
        LIMIT 1
        """
    )
    suspend fun getLastDecidedPhoto(sessionId: Long): SessionPhotoEntity?

    @Query(
        """
        UPDATE review_sessions
        SET totalCount = :totalCount,
            reviewedCount = :reviewedCount,
            keptCount = :keptCount,
            queuedDeleteCount = :queuedDeleteCount,
            currentIndex = :currentIndex,
            status = :status,
            coverUriString = :coverUriString,
            updatedAt = :updatedAt
        WHERE sessionId = :sessionId
        """
    )
    suspend fun updateSessionSummary(
        sessionId: Long,
        totalCount: Int,
        reviewedCount: Int,
        keptCount: Int,
        queuedDeleteCount: Int,
        currentIndex: Int,
        status: SessionStatus,
        coverUriString: String?,
        updatedAt: Long
    )

    @Query(
        """
        UPDATE review_sessions
        SET status = :status, updatedAt = :updatedAt
        WHERE sessionId = :sessionId
        """
    )
    suspend fun updateSessionStatus(
        sessionId: Long,
        status: SessionStatus,
        updatedAt: Long
    )

    @Query("DELETE FROM review_sessions WHERE sessionId = :sessionId")
    suspend fun deleteSession(sessionId: Long)

    @Query(
        """
        DELETE FROM review_sessions
        WHERE albumId = :albumId AND status IN ('ACTIVE', 'PAUSED')
        """
    )
    suspend fun deleteUnfinishedSessionsForAlbum(albumId: String)

    @Query("SELECT DISTINCT sessionId FROM session_photos WHERE mediaId IN (:mediaIds)")
    suspend fun getSessionIdsContainingMedia(mediaIds: List<Long>): List<Long>

    @Query("DELETE FROM session_photos WHERE mediaId IN (:mediaIds)")
    suspend fun deletePhotosFromAllSessions(mediaIds: List<Long>)

    @Query(
        """
        UPDATE session_photos
        SET decision = :newDecision
        WHERE mediaId IN (:mediaIds) AND decision = :oldDecision
        """
    )
    suspend fun updateDecisionAcrossSessions(
        mediaIds: List<Long>,
        oldDecision: PhotoDecision,
        newDecision: PhotoDecision
    )

    @Query(
        """
        SELECT * FROM session_photos
        WHERE sessionId = :sessionId AND decision = 'PENDING'
        ORDER BY orderIndex ASC
        LIMIT :limit
        """
    )
    fun observePendingPhotos(sessionId: Long, limit: Int): Flow<List<SessionPhotoEntity>>

    @Query(
        """
        SELECT COALESCE(SUM(sizeBytes), 0) FROM session_photos
        WHERE sessionId = :sessionId AND decision = 'DELETE'
        """
    )
    fun observeQueuedBytes(sessionId: Long): Flow<Long>

    @Query("SELECT COUNT(*) FROM session_photos WHERE sessionId = :sessionId")
    suspend fun countPhotos(sessionId: Long): Int

    @Query("SELECT COUNT(*) FROM session_photos WHERE sessionId = :sessionId AND decision = :decision")
    suspend fun countByDecision(sessionId: Long, decision: PhotoDecision): Int

    @Query(
        """
        SELECT * FROM session_photos
        WHERE sessionId = :sessionId AND decision = 'PENDING'
        ORDER BY orderIndex ASC
        LIMIT 1
        """
    )
    suspend fun getFirstPending(sessionId: Long): SessionPhotoEntity?
}
