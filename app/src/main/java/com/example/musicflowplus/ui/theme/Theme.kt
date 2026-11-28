package com.example.musicflowplus.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val MidnightColorScheme = darkColorScheme(
    primary = MidnightBlue,
    onPrimary = MidnightText,
    primaryContainer = MidnightElevated,
    onPrimaryContainer = MidnightText,
    secondary = MidnightBlueGlow,
    background = MidnightBackground,
    onBackground = MidnightText,
    surface = MidnightSecondary,
    onSurface = MidnightText,
    surfaceVariant = MidnightCard,
    onSurfaceVariant = MidnightMuted,
    outline = MidnightDivider,
    error = MidnightError,
    onError = MidnightBackground
)

@Composable
fun MusicFlowPlusTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MidnightColorScheme,
        typography = MusicFlowTypography,
        content = content
    )
}