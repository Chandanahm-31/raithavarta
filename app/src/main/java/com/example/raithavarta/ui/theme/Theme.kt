package com.raithavarta.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = GreenAccent,
    onPrimary = SurfaceDark,
    primaryContainer = GreenMid,
    onPrimaryContainer = GreenSoft,
    secondary = EarthLight,
    onSecondary = SurfaceDark,
    secondaryContainer = EarthBrown,
    onSecondaryContainer = EarthCream,
    tertiary = SkyBlue,
    background = BackgroundDark,
    onBackground = TextPrimaryDark,
    surface = SurfaceDarkMode,
    onSurface = TextPrimaryDark,
    surfaceVariant = CardDark,
    onSurfaceVariant = TextSecondaryDark,
    error = ErrorRed,
    outline = GreenMid
)

private val LightColorScheme = lightColorScheme(
    primary = GreenMid,
    onPrimary = Color.White,
    primaryContainer = GreenSoft,
    onPrimaryContainer = GreenDark,
    secondary = EarthBrown,
    onSecondary = Color.White,
    secondaryContainer = EarthWarm,
    onSecondaryContainer = EarthBrown,
    tertiary = RainBlue,
    background = BackgroundLight,
    onBackground = TextPrimaryLight,
    surface = SurfaceLight,
    onSurface = TextPrimaryLight,
    surfaceVariant = CardLight,
    onSurfaceVariant = TextSecondaryLight,
    error = ErrorRed,
    outline = GreenLight
)

@Composable
fun RaithaVartaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = Color.Transparent.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = RaithaTypography,
        content = content
    )
}