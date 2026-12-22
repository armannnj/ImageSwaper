package com.arrta.imageswaper.data.media

import android.app.RecoverableSecurityException
import android.content.ContentResolver
import android.content.ContentUris
import android.content.Context
import android.content.IntentSender
import android.database.ContentObserver
import android.net.Uri
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.provider.MediaStore
import com.arrta.imageswaper.domain.model.PhotoItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.withContext
import java.io.File

sealed interface SystemDeleteAction {
    data class LaunchSystemPrompt(
        val intentSender: IntentSender,
        val currentBatchIds: List<Long>,
        val remainingIds: List<Long> = emptyList()
    ) : SystemDeleteAction

    data class Completed(
        val deletedIds: List<Long>,
        val alreadyMissingIds: List<Long> = emptyList(),
        val failedCount: Int = 0
    ) : SystemDeleteAction

    data class Error(val message: String) : SystemDeleteAction
}

data class RawMediaPhoto(
    val item: PhotoItem,
    val relativePath: String
)

class MediaStoreDataSource(
    private val context: Context
) {
    private val contentResolver: ContentResolver
        get() = context.contentResolver

    fun observeMediaStoreChanges(): Flow<Unit> = callbackFlow {
        val observer = object : ContentObserver(Handler(Looper.getMainLooper())) {
            override fun onChange(selfChange: Boolean) {
                trySend(Unit)
            }
        }
        runCatching {
            contentResolver.registerContentObserver(
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                true,
                observer
            )
        }
        awaitClose {
            runCatching { contentResolver.unregisterContentObserver(observer) }
        }
    }.conflate()

    suspend fun queryAllPhotos(): List<RawMediaPhoto> = withContext(Dispatchers.IO) {
        val collection: Uri = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            MediaStore.Images.Media.getContentUri(MediaStore.VOLUME_EXTERNAL)
        } else {
            MediaStore.Images.Media.EXTERNAL_CONTENT_URI
        }

        val pathColumn = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            MediaStore.Images.Media.RELATIVE_PATH
        } else {
            @Suppress("DEPRECATION")
            MediaStore.Images.Media.DATA
        }

        val projection = arrayOf(
            MediaStore.Images.Media._ID,
            MediaStore.Images.Media.DISPLAY_NAME,
            MediaStore.Images.Media.BUCKET_ID,
            MediaStore.Images.Media.BUCKET_DISPLAY_NAME,
            MediaStore.Images.Media.DATE_ADDED,
            MediaStore.Images.Media.DATE_TAKEN,
            MediaStore.Images.Media.SIZE,
            MediaStore.Images.Media.WIDTH,
            MediaStore.Images.Media.HEIGHT,
            MediaStore.Images.Media.MIME_TYPE,
            pathColumn
        )

        val selection = when {
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.R ->
                "${MediaStore.Images.Media.IS_PENDING} = 0 AND ${MediaStore.Images.Media.IS_TRASHED} = 0"
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q ->
                "${MediaStore.Images.Media.IS_PENDING} = 0"
            else -> null
        }

        val sortOrder = "${MediaStore.Images.Media.DATE_ADDED} DESC, ${MediaStore.Images.Media._ID} DESC"
        val results = ArrayList<RawMediaPhoto>()

        runCatching {
            contentResolver.query(
                collection,
                projection,
                selection,
                null,
                sortOrder
            )?.use { cursor ->
                val idCol = cursor.getColumnIndexOrThrow(MediaStore.Images.Media._ID)
                val nameCol = cursor.getColumnIndex(MediaStore.Images.Media.DISPLAY_NAME)
                val bucketIdCol = cursor.getColumnIndex(MediaStore.Images.Media.BUCKET_ID)
                val bucketNameCol = cursor.getColumnIndex(MediaStore.Images.Media.BUCKET_DISPLAY_NAME)
                val dateAddedCol = cursor.getColumnIndex(MediaStore.Images.Media.DATE_ADDED)
                val dateTakenCol = cursor.getColumnIndex(MediaStore.Images.Media.DATE_TAKEN)
                val sizeCol = cursor.getColumnIndex(MediaStore.Images.Media.SIZE)
                val widthCol = cursor.getColumnIndex(MediaStore.Images.Media.WIDTH)
                val heightCol = cursor.getColumnIndex(MediaStore.Images.Media.HEIGHT)
                val mimeCol = cursor.getColumnIndex(MediaStore.Images.Media.MIME_TYPE)
                val pathCol = cursor.getColumnIndex(pathColumn)

                while (cursor.moveToNext()) {
                    val id = cursor.getLong(idCol)
                    val contentUri = ContentUris.withAppendedId(
                        MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                        id
                    )
                    val rawPath = if (pathCol >= 0 && !cursor.isNull(pathCol)) {
                        cursor.getString(pathCol).orEmpty()
                    } else {
                        ""
                    }
                    val relativePath = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                        rawPath
                    } else {
                        rawPath.takeIf { it.isNotBlank() }?.let { File(it).parent.orEmpty() }.orEmpty()
                    }

                    val fallbackFolder = relativePath
                        .trimEnd('/', '\\')
                        .substringAfterLast('/', "")
                        .substringAfterLast('\\', "")
                        .ifBlank { "Pictures" }

                    val rawBucketName = if (bucketNameCol >= 0 && !cursor.isNull(bucketNameCol)) {
                        cursor.getString(bucketNameCol)?.takeIf { it.isNotBlank() } ?: fallbackFolder
                    } else {
                        fallbackFolder
                    }

                    val bucketId = if (bucketIdCol >= 0 && !cursor.isNull(bucketIdCol)) {
                        cursor.getString(bucketIdCol)?.takeIf { it.isNotBlank() }
                            ?: rawBucketName.lowercase().hashCode().toString()
                    } else {
                        rawBucketName.lowercase().hashCode().toString()
                    }

                    val category = AlbumCategorizer.categorize(rawBucketName, relativePath)
                    val normalizedBucketName = AlbumCategorizer.normalizeDisplayName(rawBucketName, category)

                    val displayName = if (nameCol >= 0 && !cursor.isNull(nameCol)) {
                        cursor.getString(nameCol)?.takeIf { it.isNotBlank() } ?: "IMG_$id"
                    } else {
                        "IMG_$id"
                    }

                    val dateAddedSec = if (dateAddedCol >= 0 && !cursor.isNull(dateAddedCol)) {
                        cursor.getLong(dateAddedCol)
                    } else {
                        0L
                    }
                    val dateTakenMs = if (dateTakenCol >= 0 && !cursor.isNull(dateTakenCol)) {
                        cursor.getLong(dateTakenCol).takeIf { it > 0L } ?: (dateAddedSec * 1000L)
                    } else {
                        dateAddedSec * 1000L
                    }

                    val sizeBytes = if (sizeCol >= 0 && !cursor.isNull(sizeCol)) {
                        cursor.getLong(sizeCol).coerceAtLeast(0L)
                    } else {
                        0L
                    }
                    val width = if (widthCol >= 0 && !cursor.isNull(widthCol)) cursor.getInt(widthCol) else 0
                    val height = if (heightCol >= 0 && !cursor.isNull(heightCol)) cursor.getInt(heightCol) else 0
                    val mimeType = if (mimeCol >= 0 && !cursor.isNull(mimeCol)) {
                        cursor.getString(mimeCol) ?: "image/jpeg"
                    } else {
                        "image/jpeg"
                    }

                    results.add(
                        RawMediaPhoto(
                            item = PhotoItem(
                                id = id,
                                uri = contentUri,
                                displayName = displayName,
                                bucketId = bucketId,
                                bucketName = normalizedBucketName,
                                dateTakenMillis = dateTakenMs,
                                sizeBytes = sizeBytes,
                                width = width,
                                height = height,
                                mimeType = mimeType
                            ),
                            relativePath = relativePath
                        )
                    )
                }
            }
        }

        results
    }

    suspend fun queryExistingIds(candidateIds: List<Long>): Set<Long> = withContext(Dispatchers.IO) {
        if (candidateIds.isEmpty()) return@withContext emptySet()
        val found = HashSet<Long>(candidateIds.size)
        val projection = arrayOf(MediaStore.Images.Media._ID)

        candidateIds.chunked(400).forEach { chunk ->
            val placeholders = chunk.joinToString(",") { "?" }
            val args = chunk.map { it.toString() }.toTypedArray()
            runCatching {
                contentResolver.query(
                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                    projection,
                    "${MediaStore.Images.Media._ID} IN ($placeholders)",
                    args,
                    null
                )?.use { cursor ->
                    val idCol = cursor.getColumnIndexOrThrow(MediaStore.Images.Media._ID)
                    while (cursor.moveToNext()) {
                        found.add(cursor.getLong(idCol))
                    }
                }
            }
        }
        found
    }

    /**
     * Initiates permanent photo deletion using Android's system deletion confirmation flow on API 30+,
     * RecoverableSecurityException flow on API 29, and ContentResolver deletion on API 26-28.
     */
    suspend fun prepareOrExecuteDelete(targetIds: List<Long>): SystemDeleteAction = withContext(Dispatchers.IO) {
        if (targetIds.isEmpty()) {
            return@withContext SystemDeleteAction.Completed(emptyList())
        }

        val existingSet = queryExistingIds(targetIds)
        val alreadyMissing = targetIds.filterNot { it in existingSet }
        val activeIds = targetIds.filter { it in existingSet }

        if (activeIds.isEmpty()) {
            return@withContext SystemDeleteAction.Completed(
                deletedIds = emptyList(),
                alreadyMissingIds = alreadyMissing
            )
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            return@withContext runCatching {
                val batchSize = 200
                val batchIds = activeIds.take(batchSize)
                val remaining = activeIds.drop(batchSize)
                val uris = batchIds.map { id ->
                    ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, id)
                }
                val pendingIntent = MediaStore.createDeleteRequest(contentResolver, uris)
                SystemDeleteAction.LaunchSystemPrompt(
                    intentSender = pendingIntent.intentSender,
                    currentBatchIds = batchIds + alreadyMissing,
                    remainingIds = remaining
                )
            }.getOrElse { error ->
                SystemDeleteAction.Error(error.localizedMessage ?: "Unable to start system deletion prompt.")
            }
        }

        // API 26 - 29 path
        val deletedIds = ArrayList<Long>()
        var failedCount = 0

        for (index in activeIds.indices) {
            val mediaId = activeIds[index]
            val uri = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, mediaId)
            try {
                val rows = contentResolver.delete(uri, null, null)
                if (rows > 0) {
                    deletedIds.add(mediaId)
                } else {
                    failedCount++
                }
            } catch (securityException: SecurityException) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q &&
                    securityException is RecoverableSecurityException
                ) {
                    val remainingAfterThis = activeIds.drop(index + 1)
                    return@withContext SystemDeleteAction.LaunchSystemPrompt(
                        intentSender = securityException.userAction.actionIntent.intentSender,
                        currentBatchIds = listOf(mediaId) + deletedIds + alreadyMissing,
                        remainingIds = remainingAfterThis
                    )
                } else {
                    failedCount++
                }
            } catch (_: Exception) {
                failedCount++
            }
        }

        SystemDeleteAction.Completed(
            deletedIds = deletedIds,
            alreadyMissingIds = alreadyMissing,
            failedCount = failedCount
        )
    }

    /**
     * Called on API 29 after user grants RecoverableSecurityException for a single item,
     * and verifies actual removal across API 29-37+.
     */
    suspend fun finalizePostSystemPrompt(batchIds: List<Long>): List<Long> = withContext(Dispatchers.IO) {
        if (batchIds.isEmpty()) return@withContext emptyList()

        if (Build.VERSION.SDK_INT == Build.VERSION_CODES.Q) {
            // On Android 10, granting RecoverableSecurityException grants write permission;
            // we must now invoke contentResolver.delete for any remaining item in batchIds.
            val stillExisting = queryExistingIds(batchIds)
            stillExisting.forEach { id ->
                val uri = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, id)
                runCatching { contentResolver.delete(uri, null, null) }
            }
        }

        val remainingInStore = queryExistingIds(batchIds)
        batchIds.filterNot { it in remainingInStore }
    }
}
