package com.arrta.imageswaper.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.arrta.imageswaper.data.local.dao.DeletionQueueDao
import com.arrta.imageswaper.data.local.dao.SessionDao
import com.arrta.imageswaper.data.local.entity.DeletionQueueEntity
import com.arrta.imageswaper.data.local.entity.ReviewSessionEntity
import com.arrta.imageswaper.data.local.entity.ReviewedPhotoEntity
import com.arrta.imageswaper.data.local.entity.SessionPhotoEntity

@Database(
    entities = [
        ReviewSessionEntity::class,
        SessionPhotoEntity::class,
        DeletionQueueEntity::class,
        ReviewedPhotoEntity::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun sessionDao(): SessionDao
    abstract fun deletionQueueDao(): DeletionQueueDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "image_swaper.db"
                )
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
