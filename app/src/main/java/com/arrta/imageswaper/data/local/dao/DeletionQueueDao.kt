package com.arrta.imageswaper.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.arrta.imageswaper.data.local.entity.DeletionQueueEntity
import com.arrta.imageswaper.data.local.entity.ReviewedPhotoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DeletionQueueDao {

    @Query("SELECT * FROM deletion_queue ORDER BY markedAt DESC")
    fun observeDeletionQueue(): Flow<List<DeletionQueueEntity>>

    @Query("SELECT * FROM deletion_queue ORDER BY markedAt DESC")
    suspend fun getAllQueuedPhotos(): List<DeletionQueueEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertQueuedPhoto(photo: DeletionQueueEntity)

    @Query("DELETE FROM deletion_queue WHERE mediaId IN (:mediaIds)")
    suspend fun deleteFromQueue(mediaIds: List<Long>)

    @Query("DELETE FROM deletion_queue")
    suspend fun clearQueue()

    @Query("SELECT * FROM reviewed_photos")
    fun observeReviewedPhotos(): Flow<List<ReviewedPhotoEntity>>

    @Query("SELECT * FROM reviewed_photos")
    suspend fun getReviewedPhotos(): List<ReviewedPhotoEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertReviewedPhoto(entity: ReviewedPhotoEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertReviewedPhotos(entities: List<ReviewedPhotoEntity>)

    @Query("DELETE FROM reviewed_photos WHERE mediaId IN (:mediaIds)")
    suspend fun deleteReviewedPhotos(mediaIds: List<Long>)
}
