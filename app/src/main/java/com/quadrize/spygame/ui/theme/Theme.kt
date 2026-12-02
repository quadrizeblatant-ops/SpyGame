package com.quadrize.spygame.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val SpyColorScheme = darkColorScheme(
    primary = SpyRed,
    onPrimary = SpyButtonText,
    primaryContainer = SpyOutline,
    onPrimaryContainer = SpyText,
    secondary = SpyMutedText,
    onSecondary = SpyButtonText,
    secondaryContainer = SpySurface,
    onSecondaryContainer = SpyText,
    background = SpyBackground,
    onBackground = SpyText,
    surface = SpyBackground,
    onSurface = SpyText,
    surfaceVariant = SpySurface,
    onSurfaceVariant = SpyMutedText,
    outline = SpyMutedText,
    outlineVariant = SpyOutline,
    surfaceContainer = SpySurface
)

@Composable
fun SpyGameTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = SpyColorScheme,
        typography = Typography,
        content = content
    )
}
