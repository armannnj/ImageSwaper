package com.arrta.imageswaper.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CameraAlt
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material.icons.outlined.Screenshot
import androidx.compose.material.icons.outlined.Share
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.arrta.imageswaper.domain.model.AlbumCategory
import com.arrta.imageswaper.ui.theme.BrandIndigo
import com.arrta.imageswaper.ui.theme.CategorySky
import com.arrta.imageswaper.ui.theme.CategoryViolet
import com.arrta.imageswaper.ui.theme.CategoryWhatsApp
import com.arrta.imageswaper.ui.theme.KeepEmerald
import com.arrta.imageswaper.ui.theme.TextSecondary
import com.arrta.imageswaper.ui.theme.UndoAmber
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

object FormatUtils {

    private val photoDateFormatter: DateTimeFormatter =
        DateTimeFormatter.ofPattern("MMM d, yyyy", Locale.getDefault())

    private val photoDateTimeFormatter: DateTimeFormatter =
        DateTimeFormatter.ofPattern("MMM d, yyyy • HH:mm", Locale.getDefault())

    fun formatBytes(bytes: Long): String {
        val safeBytes = bytes.coerceAtLeast(0L)
        return when {
            safeBytes >= 1_073_741_824L -> String.format(
                Locale.US,
                "%.2f GB",
                safeBytes / 1_073_741_824.0
            )
            safeBytes >= 1_048_576L -> {
                val mb = safeBytes / 1_048_576.0
                if (mb >= 100.0) {
                    String.format(Locale.US, "%.0f MB", mb)
                } else {
                    String.format(Locale.US, "%.1f MB", mb)
                }
            }
            safeBytes >= 1024L -> String.format(Locale.US, "%d KB", safeBytes / 1024L)
            else -> "$safeBytes B"
        }
    }

    fun formatPhotoDate(
        epochMillis: Long,
        includeTime: Boolean = false,
        locale: Locale = Locale.getDefault(),
        unknownFallback: String = "Unknown date"
    ): String {
        if (epochMillis <= 0L) return unknownFallback
        return runCatching {
            val zoned = Instant.ofEpochMilli(epochMillis).atZone(ZoneId.systemDefault())
            val formatter = if (includeTime) {
                photoDateTimeFormatter.withLocale(locale)
            } else {
                photoDateFormatter.withLocale(locale)
            }
            formatter.format(zoned)
        }.getOrDefault(unknownFallback)
    }

    fun formatDimensions(width: Int, height: Int): String? {
        return if (width > 0 && height > 0) "${width}×${height}" else null
    }

    fun categoryIcon(category: AlbumCategory): ImageVector {
        return when (category) {
            AlbumCategory.ALL_PHOTOS -> Icons.Outlined.PhotoLibrary
            AlbumCategory.CAMERA -> Icons.Outlined.CameraAlt
            AlbumCategory.SCREENSHOTS -> Icons.Outlined.Screenshot
            AlbumCategory.DOWNLOADS -> Icons.Outlined.Download
            AlbumCategory.WHATSAPP -> Icons.Outlined.ChatBubbleOutline
            AlbumCategory.SOCIAL -> Icons.Outlined.Share
            AlbumCategory.OTHER -> Icons.Outlined.Folder
        }
    }

    fun categoryAccentColor(category: AlbumCategory): Color {
        return when (category) {
            AlbumCategory.ALL_PHOTOS -> BrandIndigo
            AlbumCategory.CAMERA -> KeepEmerald
            AlbumCategory.SCREENSHOTS -> CategoryViolet
            AlbumCategory.DOWNLOADS -> CategorySky
            AlbumCategory.WHATSAPP -> CategoryWhatsApp
            AlbumCategory.SOCIAL -> UndoAmber
            AlbumCategory.OTHER -> TextSecondary
        }
    }
}
