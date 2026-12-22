package com.arrta.imageswaper

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.arrta.imageswaper.ui.i18n.LocalAppStrings
import com.arrta.imageswaper.ui.i18n.stringsFor
import com.arrta.imageswaper.ui.language.LanguageOnboardingScreen
import com.arrta.imageswaper.ui.navigation.ImageSwaperNavGraph
import com.arrta.imageswaper.ui.theme.ImageSwaperTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        runCatching {
            enableEdgeToEdge(
                statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
                navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
            )
        }

        val container = (application as ImageSwaperApp).container
        val languagePreferences = container.languagePreferences

        setContent {
            val languageState by languagePreferences.state.collectAsStateWithLifecycle()
            val appStrings = remember(languageState.language) {
                stringsFor(languageState.language)
            }
            val layoutDirection = if (languageState.language.isRtl) {
                LayoutDirection.Rtl
            } else {
                LayoutDirection.Ltr
            }

            CompositionLocalProvider(
                LocalAppStrings provides appStrings,
                LocalLayoutDirection provides layoutDirection
            ) {
                ImageSwaperTheme {
                    if (!languageState.hasSelectedLanguage) {
                        LanguageOnboardingScreen(
                            selectedLanguage = languageState.language,
                            onPreviewLanguage = languagePreferences::previewLanguage,
                            onConfirmLanguage = { language ->
                                languagePreferences.setLanguage(language, markSelected = true)
                            }
                        )
                    } else {
                        val repository = remember(container) { container.repository }
                        ImageSwaperNavGraph(
                            repository = repository,
                            selectedLanguage = languageState.language,
                            onLanguageSelected = { language ->
                                languagePreferences.setLanguage(language, markSelected = true)
                            }
                        )
                    }
                }
            }
        }
    }
}
