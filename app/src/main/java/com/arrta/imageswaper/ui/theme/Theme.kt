package com.arrta.imageswaper.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val PremiumDarkColorScheme = darkColorScheme(
    primary = BrandIndigo,
    onPrimary = Color(0xFF0A0C16),
    primaryContainer = BrandIndigoContainer,
    onPrimaryContainer = TextPrimary,
    secondary = KeepEmerald,
    onSecondary = Color(0xFF041F17),
    secondaryContainer = KeepEmeraldContainer,
    onSecondaryContainer = KeepEmerald,
    tertiary = UndoAmber,
    onTertiary = Color(0xFF211702),
    tertiaryContainer = UndoAmberContainer,
    onTertiaryContainer = UndoAmber,
    error = DeleteCoral,
    onError = Color(0xFF28050E),
    errorContainer = DeleteCoralContainer,
    onErrorContainer = DeleteCoral,
    background = ObsidianBackground,
    onBackground = TextPrimary,
    surface = GraphiteSurface,
    onSurface = TextPrimary,
    surfaceVariant = GraphiteCard,
    onSurfaceVariant = TextSecondary,
    surfaceContainerLowest = ObsidianBackground,
    surfaceContainerLow = GraphiteSurface,
    surfaceContainer = GraphiteCard,
    surfaceContainerHigh = GraphiteElevated,
    surfaceContainerHighest = GraphiteSubtle,
    outline = StrongBorder,
    outlineVariant = HairlineBorder
)

@Composable
fun ImageSwaperTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = PremiumDarkColorScheme,
        typography = Typography,
        content = content
    )
}
