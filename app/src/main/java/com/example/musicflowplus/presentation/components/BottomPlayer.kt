package com.example.musicflowplus.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import com.example.musicflowplus.ui.theme.MidnightBlue
import com.example.musicflowplus.ui.theme.MidnightCard
import com.example.musicflowplus.ui.theme.MidnightDivider
import com.example.musicflowplus.ui.theme.MidnightMuted
import com.example.musicflowplus.ui.theme.NeonPink
import com.example.musicflowplus.ui.theme.NeonPurple
import com.example.musicflowplus.ui.theme.NeonBlue

@Composable
fun BottomPlayer(title: String, artist: String, isPlaying: Boolean, progress: Float, imageUrl: String, onClick: () -> Unit, onToggle: () -> Unit) {
    Surface(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp).fillMaxWidth().clip(RoundedCornerShape(18.dp)).clickable(onClick = onClick), color = MidnightCard, border = androidx.compose.foundation.BorderStroke(1.dp, NeonPurple.copy(alpha = .62f)), tonalElevation = 8.dp) {
        Column {
            Row(modifier = Modifier.padding(start = 10.dp, end = 6.dp, top = 8.dp, bottom = 7.dp), verticalAlignment = Alignment.CenterVertically) {
                MusicArtwork(imageUrl = imageUrl, size = 46.dp)
                Column(modifier = Modifier.weight(1f).padding(horizontal = 10.dp)) {
                    Text(title, style = MaterialTheme.typography.titleMedium, maxLines = 1)
                    Text(artist, style = MaterialTheme.typography.bodyMedium, color = MidnightMuted, maxLines = 1)
                }
                IconButton(onClick = onToggle, modifier = Modifier.size(42.dp).clip(androidx.compose.foundation.shape.CircleShape).background(Brush.linearGradient(listOf(NeonPink, NeonPurple)))) {
                    Icon(if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow, contentDescription = if (isPlaying) "Пауза" else "Воспроизвести", tint = Color.White)
                }
            }
            LinearProgressIndicator(progress = { progress.coerceIn(0f, 1f) }, modifier = Modifier.fillMaxWidth().height(3.dp), color = NeonPink, trackColor = NeonBlue.copy(alpha = .16f))
        }
    }
}
