package com.arrta.imageswaper.di

import android.content.Context
import com.arrta.imageswaper.data.local.AppDatabase
import com.arrta.imageswaper.data.local.LanguagePreferences
import com.arrta.imageswaper.data.media.MediaStoreDataSource
import com.arrta.imageswaper.data.repository.PhotoCleanRepository

class AppContainer(context: Context) {
    private val appContext = context.applicationContext

    val languagePreferences: LanguagePreferences by lazy {
        LanguagePreferences(appContext)
    }

    val database: AppDatabase by lazy {
        AppDatabase.getInstance(appContext)
    }

    val mediaStoreDataSource: MediaStoreDataSource by lazy {
        MediaStoreDataSource(appContext)
    }

    val repository: PhotoCleanRepository by lazy {
        PhotoCleanRepository(
            database = database,
            mediaStoreDataSource = mediaStoreDataSource
        )
    }
}
