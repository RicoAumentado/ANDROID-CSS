package com.example.androidcss.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = NeonCyan,
    secondary = Magenta,
    tertiary = Magenta,
    background = DeepNavyBlue,
    surface = SemiTransparentDarkBlue,
    onPrimary = White,
    onSecondary = White,
    onTertiary = White,
    onBackground = White,
    onSurface = White
)

private val LightColorScheme = lightColorScheme(
    primary = NeonCyan,
    secondary = Magenta,
    tertiary = Magenta,
    background = White,
    surface = SemiTransparentDarkBlue,
    onPrimary = DeepNavyBlue,
    onSecondary = White,
    onTertiary = White,
    onBackground = DeepNavyBlue,
    onSurface = DeepNavyBlue
)

@Composable
fun ANDROIDCSSTheme(
    darkTheme: Boolean = true, // Force dark theme for SkillBoost CSS
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false, // Disable dynamic color to use custom theme
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}