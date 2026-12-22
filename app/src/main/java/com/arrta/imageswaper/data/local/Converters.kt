package com.arrta.imageswaper.data.local

import androidx.room.TypeConverter
import com.arrta.imageswaper.domain.model.PhotoDecision
import com.arrta.imageswaper.domain.model.SessionStatus

class Converters {
    @TypeConverter
    fun fromPhotoDecision(decision: PhotoDecision): String = decision.name

    @TypeConverter
    fun toPhotoDecision(value: String): PhotoDecision =
        runCatching { PhotoDecision.valueOf(value) }.getOrDefault(PhotoDecision.PENDING)

    @TypeConverter
    fun fromSessionStatus(status: SessionStatus): String = status.name

    @TypeConverter
    fun toSessionStatus(value: String): SessionStatus =
        runCatching { SessionStatus.valueOf(value) }.getOrDefault(SessionStatus.PAUSED)
}
