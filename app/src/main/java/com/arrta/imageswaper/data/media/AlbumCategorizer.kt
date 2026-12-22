package com.arrta.imageswaper.data.media

import com.arrta.imageswaper.domain.model.AlbumCategory

object AlbumCategorizer {

    fun categorize(bucketName: String, relativePath: String): AlbumCategory {
        val nameLower = bucketName.trim().lowercase()
        val pathLower = relativePath.trim().lowercase()

        return when {
            nameLower.contains("whatsapp") || pathLower.contains("whatsapp") ->
                AlbumCategory.WHATSAPP

            nameLower.contains("screenshot") || pathLower.contains("screenshot") ->
                AlbumCategory.SCREENSHOTS

            nameLower == "camera" ||
                nameLower == "100andro" ||
                nameLower == "100media" ||
                pathLower.startsWith("dcim/camera") ||
                (nameLower == "dcim" && !pathLower.contains("screenshot")) ->
                AlbumCategory.CAMERA

            nameLower == "download" ||
                nameLower == "downloads" ||
                pathLower.startsWith("download/") ||
                pathLower == "download" ->
                AlbumCategory.DOWNLOADS

            nameLower.contains("telegram") ||
                nameLower.contains("instagram") ||
                nameLower.contains("snapchat") ||
                nameLower.contains("messenger") ||
                nameLower.contains("facebook") ||
                nameLower.contains("twitter") ||
                nameLower.contains("reddit") ||
                nameLower.contains("tiktok") ->
                AlbumCategory.SOCIAL

            else -> AlbumCategory.OTHER
        }
    }

    fun normalizeDisplayName(bucketName: String, category: AlbumCategory): String {
        val trimmed = bucketName.trim()
        if (trimmed.isEmpty()) return category.label
        return when {
            trimmed.equals("Download", ignoreCase = true) -> "Downloads"
            trimmed.equals("100ANDRO", ignoreCase = true) -> "Camera"
            else -> trimmed
        }
    }
}
