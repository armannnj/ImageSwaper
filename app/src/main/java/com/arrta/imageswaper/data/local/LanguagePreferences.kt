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

    private val prefs = context.applicationContext.getSharedPreferences(
        PREFS_NAME,
        Context.MODE_PRIVATE
    )

    private val _state = MutableStateFlow(loadInitialState())
    val state: StateFlow<LanguagePreferenceState> = _state.asStateFlow()

    private fun loadInitialState(): LanguagePreferenceState {
        val hasSelected = prefs.getBoolean(KEY_HAS_SELECTED, false)
        val savedCode = prefs.getString(KEY_LANGUAGE_CODE, null)
        val language = if (savedCode != null) {
            AppLanguage.fromCode(savedCode)
        } else {
            AppLanguage.detectSystemDefault()
        }
        return LanguagePreferenceState(
            language = language,
            hasSelectedLanguage = hasSelected
        )
    }

    fun previewLanguage(language: AppLanguage) {
        _state.value = _state.value.copy(language = language)
    }

    fun setLanguage(language: AppLanguage, markSelected: Boolean = true) {
        prefs.edit()
            .putString(KEY_LANGUAGE_CODE, language.code)
            .putBoolean(KEY_HAS_SELECTED, markSelected || _state.value.hasSelectedLanguage)
            .apply()
        _state.value = LanguagePreferenceState(
            language = language,
            hasSelectedLanguage = markSelected || _state.value.hasSelectedLanguage
        )
    }

    companion object {
        private const val PREFS_NAME = "image_swaper_preferences"
        private const val KEY_LANGUAGE_CODE = "selected_language_code"
        private const val KEY_HAS_SELECTED = "has_selected_language"
    }
}
