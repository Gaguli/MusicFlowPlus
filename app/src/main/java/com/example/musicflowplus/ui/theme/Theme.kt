package com.example.musicflowplus.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val MusicFlowColorScheme = darkColorScheme(
    primary = MusicFlowBlue,
    onPrimary = MusicFlowOnBackground,
    background = MusicFlowBackground,
    onBackground = MusicFlowOnBackground,
    surface = MusicFlowSurface,
    onSurface = MusicFlowOnBackground,
    surfaceVariant = MusicFlowSurfaceVariant,
    onSurfaceVariant = MusicFlowMuted
)

@Composable
fun MusicFlowPlusTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = MusicFlowColorScheme, typography = Typography(), content = content)
}
