package com.arrta.imageswaper.domain.model

enum class StorageAccessState {
    FULL,
    PARTIAL,
    DENIED;

    val canReadPhotos: Boolean
        get() = this == FULL || this == PARTIAL
}

enum class AlbumCategory(val sortPriority: Int, val label: String) {
    ALL_PHOTOS(0, "All Photos"),
    CAMERA(1, "Camera"),
    SCREENSHOTS(2, "Screenshots"),
    DOWNLOADS(3, "Downloads"),
    WHATSAPP(4, "WhatsApp"),
    SOCIAL(5, "Social"),
    OTHER(6, "Other")
}

enum class PhotoDecision {
    PENDING,
    KEEP,
    DELETE
}

enum class SessionStatus {
    ACTIVE,
    PAUSED,
    COMPLETED
}
