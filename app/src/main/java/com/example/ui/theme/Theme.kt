package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = MintPrimaryDark,
    secondary = MintSecondaryDark,
    tertiary = MintTertiaryDark,
    background = MintBackgroundDark,
    surface = MintSurfaceDark,
    onPrimary = MintBackgroundDark,
    onSecondary = MintBackgroundDark,
    onBackground = MintTextLight,
    onSurface = MintTextLight,
    outlineVariant = Color(0xFF4C363A),
    surfaceVariant = Color(0xFF382327)
)

private val LightColorScheme = lightColorScheme(
    primary = MintPrimaryLight,
    secondary = MintSecondaryLight,
    tertiary = MintTertiaryLight,
    background = MintBackgroundLight,
    surface = MintSurfaceLight,
    onPrimary = MintSurfaceLight,
    onSecondary = MintSurfaceLight,
    onBackground = MintTextDark,
    onSurface = MintTextDark,
    outlineVariant = Color(0xFFF2D9DE),
    surfaceVariant = Color(0xFFFCE8EB)
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // We disable dynamic color to preserve our custom organic Green theme brand
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
