package com.arrta.imageswaper.ui.permissions

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.core.content.ContextCompat
import com.arrta.imageswaper.domain.model.StorageAccessState

object StoragePermissionHelper {

    fun getStorageAccessState(context: Context): StorageAccessState {
        return when {
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE -> {
                val hasFullImages = isGranted(context, Manifest.permission.READ_MEDIA_IMAGES)
                val hasPartialVisual = isGranted(
                    context,
                    Manifest.permission.READ_MEDIA_VISUAL_USER_SELECTED
                )
                when {
                    hasFullImages -> StorageAccessState.FULL
                    hasPartialVisual -> StorageAccessState.PARTIAL
                    else -> StorageAccessState.DENIED
                }
            }

            Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU -> {
                if (isGranted(context, Manifest.permission.READ_MEDIA_IMAGES)) {
                    StorageAccessState.FULL
                } else {
                    StorageAccessState.DENIED
                }
            }

            Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q -> {
                if (isGranted(context, Manifest.permission.READ_EXTERNAL_STORAGE)) {
                    StorageAccessState.FULL
                } else {
                    StorageAccessState.DENIED
                }
            }

            else -> {
                val canRead = isGranted(context, Manifest.permission.READ_EXTERNAL_STORAGE)
                val canWrite = isGranted(context, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                if (canRead && canWrite) {
                    StorageAccessState.FULL
                } else {
                    StorageAccessState.DENIED
                }
            }
        }
    }

    fun requiredPermissions(): Array<String> {
        return when {
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE -> arrayOf(
                Manifest.permission.READ_MEDIA_IMAGES,
                Manifest.permission.READ_MEDIA_VISUAL_USER_SELECTED
            )

            Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU -> arrayOf(
                Manifest.permission.READ_MEDIA_IMAGES
            )

            Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q -> arrayOf(
                Manifest.permission.READ_EXTERNAL_STORAGE
            )

            else -> arrayOf(
                Manifest.permission.READ_EXTERNAL_STORAGE,
                Manifest.permission.WRITE_EXTERNAL_STORAGE
            )
        }
    }

    fun openAppSettings(context: Context) {
        val intent = Intent(
            Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
            Uri.fromParts("package", context.packageName, null)
        ).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        runCatching { context.startActivity(intent) }
    }

    private fun isGranted(context: Context, permission: String): Boolean {
        return ContextCompat.checkSelfPermission(
            context,
            permission
        ) == PackageManager.PERMISSION_GRANTED
    }
}
