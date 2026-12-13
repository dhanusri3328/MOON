package com.amma.tailoring.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = DarkGreen,
    onPrimary = White,
    primaryContainer = LightGreen,
    secondary = ForestGreen,
    tertiary = Gold,
    background = Cream,
    surface = White,
    onBackground = DarkGreen,
    onSurface = DarkGreen,
    error = Red
)

@Composable
fun AmmaTailoringBookTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = LightColors, typography = Typography, content = content)
}
