package com.electraguide.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// ─────────────────────────────────────────────
//  Material 3 Color Schemes
// ─────────────────────────────────────────────

private val LightColorScheme = lightColorScheme(
    primary          = ElectraBlue,
    onPrimary        = ElectraOnPrimary,
    primaryContainer = ElectraBlueContainer,
    onPrimaryContainer = ElectraOnSurface,
    secondary        = ElectraAccent,
    onSecondary      = ElectraOnPrimary,
    secondaryContainer = Color(0xFFB2EBF2),
    background       = ElectraBackground,
    onBackground     = ElectraBodyText,
    surface          = ElectraSurface,
    onSurface        = ElectraBodyText,
    surfaceVariant   = ElectraCardLight,
    error            = ElectraError,
    outline          = Color(0xFFB0BEC5),
)

private val DarkColorScheme = darkColorScheme(
    primary          = ElectraBlueLight,
    onPrimary        = Color(0xFF003087),
    primaryContainer = ElectraBlueDark,
    onPrimaryContainer = ElectraDarkOnSurface,
    secondary        = ElectraAccentLight,
    onSecondary      = Color(0xFF003B47),
    background       = ElectraDarkBackground,
    onBackground     = ElectraDarkOnSurface,
    surface          = ElectraDarkSurface,
    onSurface        = ElectraDarkOnSurface,
    surfaceVariant   = ElectraDarkCard,
    error            = Color(0xFFEF9A9A),
    outline          = Color(0xFF37474F),
)

// ─────────────────────────────────────────────
//  Dark Mode State (shared across the app)
//  Access with: LocalDarkTheme.current
// ─────────────────────────────────────────────
val LocalDarkTheme = compositionLocalOf { mutableStateOf(false) }

@Composable
fun ElectraGuideTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    // Set status bar color to match theme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view)
                .isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography  = ElectraTypography,
        content     = content
    )
}
