package com.example.stafy_android.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val StafyLightColorScheme = lightColorScheme(
    primary = Primary500,
    onPrimary = White,
    primaryContainer = Primary100,
    onPrimaryContainer = Primary700,
    secondary = LightSecondary500,
    onSecondary = White,
    secondaryContainer = LightSecondary100,
    onSecondaryContainer = LightSecondary900,
    tertiary = LightSecondary400,
    onTertiary = LightSecondary900,
    background = LightSecondary50,
    onBackground = LightSecondary900,
    surface = White,
    onSurface = LightSecondary900,
    surfaceVariant = LightSecondary100,
    onSurfaceVariant = LightSecondary500,
    outline = LightSecondary200,
    outlineVariant = LightSecondary300,
    error = Rose600,
    onError = White,
    inverseSurface = LightSecondary800,
    inverseOnSurface = LightSecondary200,
    surfaceTint = Primary500,
)

private val StafyDarkColorScheme = darkColorScheme(
    primary = Primary500,
    onPrimary = White,
    primaryContainer = Primary800,
    onPrimaryContainer = Primary200,
    secondary = DarkSecondary500,
    onSecondary = DarkSecondary900,
    secondaryContainer = DarkSecondary100,
    onSecondaryContainer = DarkSecondary900,
    tertiary = DarkSecondary400,
    onTertiary = DarkSecondary900,
    background = DarkSecondary50,
    onBackground = DarkSecondary900,
    surface = DarkSecondary100,
    onSurface = DarkSecondary900,
    surfaceVariant = DarkSecondary100,
    onSurfaceVariant = DarkSecondary500,
    outline = DarkSecondary200,
    outlineVariant = DarkSecondary300,
    error = Rose600,
    onError = White,
    inverseSurface = DarkSecondary800,
    inverseOnSurface = DarkSecondary200,
    surfaceTint = Primary500,
)

@Composable
fun StafyandroidTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Disabled to enforce exact Stafy brand colors instead of Material You.
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) StafyDarkColorScheme else StafyLightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = StafyTypography,
        content = content
    )
}