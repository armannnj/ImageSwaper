package com.arrta.imageswaper.ui.i18n

import java.util.Locale

enum class AppLanguage(
    val code: String,
    val nativeName: String,
    val englishName: String,
    val flagEmoji: String,
    val isRtl: Boolean
) {
    ENGLISH("en", "English", "English", "🇬🇧", false),
    PERSIAN("fa", "فارسی", "Persian", "🇮🇷", true),
    ARABIC("ar", "العربية", "Arabic", "🇸🇦", true),
    SPANISH("es", "Español", "Spanish", "🇪🇸", false),
    FRENCH("fr", "Français", "French", "🇫🇷", false),
    GERMAN("de", "Deutsch", "German", "🇩🇪", false),
    TURKISH("tr", "Türkçe", "Turkish", "🇹🇷", false),
    RUSSIAN("ru", "Русский", "Russian", "🇷🇺", false);

    fun toLocale(): Locale = Locale.forLanguageTag(code)

    companion object {
        fun fromCode(code: String?): AppLanguage {
            if (code.isNullOrBlank()) return ENGLISH
            return entries.firstOrNull { it.code.equals(code, ignoreCase = true) } ?: ENGLISH
        }

        fun detectSystemDefault(): AppLanguage {
            val sysLang = runCatching { Locale.getDefault().language }.getOrNull().orEmpty()
            return entries.firstOrNull { it.code.equals(sysLang, ignoreCase = true) } ?: ENGLISH
        }
    }
}
