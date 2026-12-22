package com.arrta.imageswaper.data.local

import android.content.Context
import com.arrta.imageswaper.ui.i18n.AppLanguage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class LanguagePreferenceState(
    val language: AppLanguage,
    val hasSelectedLanguage: Boolean
)

class LanguagePreferences(context: Context) {

    private val prefs = runCatching {
        context.applicationContext.getSharedPreferences(
            PREFS_NAME,
            Context.MODE_PRIVATE
        )
    }.getOrNull()

    private val _state = MutableStateFlow(loadInitialState())
    val state: StateFlow<LanguagePreferenceState> = _state.asStateFlow()

    private fun loadInitialState(): LanguagePreferenceState {
        return runCatching {
            val storage = prefs
            val hasSelected = storage?.getBoolean(KEY_HAS_SELECTED, false) ?: false
            val savedCode = storage?.getString(KEY_LANGUAGE_CODE, null)
            val language = if (!savedCode.isNullOrBlank()) {
                AppLanguage.fromCode(savedCode)
            } else {
                AppLanguage.detectSystemDefault()
            }
            LanguagePreferenceState(
                language = language,
                hasSelectedLanguage = hasSelected
            )
        }.getOrElse {
            LanguagePreferenceState(
                language = AppLanguage.detectSystemDefault(),
                hasSelectedLanguage = false
            )
        }
    }

    fun previewLanguage(language: AppLanguage) {
        _state.value = _state.value.copy(language = language)
    }

    fun setLanguage(language: AppLanguage, markSelected: Boolean = true) {
        val nextSelected = markSelected || _state.value.hasSelectedLanguage
        runCatching {
            prefs?.edit()
                ?.putString(KEY_LANGUAGE_CODE, language.code)
                ?.putBoolean(KEY_HAS_SELECTED, nextSelected)
                ?.apply()
        }
        _state.value = LanguagePreferenceState(
            language = language,
            hasSelectedLanguage = nextSelected
        )
    }

    companion object {
        private const val PREFS_NAME = "image_swaper_preferences"
        private const val KEY_LANGUAGE_CODE = "selected_language_code"
        private const val KEY_HAS_SELECTED = "has_selected_language"
    }
}
