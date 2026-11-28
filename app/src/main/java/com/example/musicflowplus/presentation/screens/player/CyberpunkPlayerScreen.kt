package com.example.musicflowplus.presentation.screens.player

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.musicflowplus.presentation.components.MusicArtwork
import com.example.musicflowplus.presentation.components.MusicFlowTopBar
import com.example.musicflowplus.presentation.player.PlayerManager
import com.example.musicflowplus.presentation.screens.favorites.FavoritesViewModel
import com.example.musicflowplus.ui.theme.MidnightBackground
import com.example.musicflowplus.ui.theme.MidnightCard
import com.example.musicflowplus.ui.theme.MidnightMuted
import com.example.musicflowplus.ui.theme.NeonBlue
import com.example.musicflowplus.ui.theme.NeonPink
import com.example.musicflowplus.ui.theme.NeonPurple
import com.example.musicflowplus.ui.theme.NeonRed
import kotlinx.coroutines.launch

@Composable
fun CyberpunkPlayerScreen(onBackClick: () -> Unit, favoritesViewModel: FavoritesViewModel = hiltViewModel()) {
    val track by PlayerManager.currentTrack.collectAsState()
    val isPlaying by PlayerManager.isPlaying.collectAsState()
    val progress by PlayerManager.progress.collectAsState()
    val position by PlayerManager.positionText.collectAsState()
    val duration by PlayerManager.durationText.collectAsState()
    val favorites by favoritesViewModel.favoriteTracks.collectAsState()
    val scope = rememberCoroutineScope()
    val current = track
    val isFavorite = current?.let { item -> favorites.any { it.id == item.id } } == true
    val favoriteColor by animateColorAsState(if (isFavorite) NeonRed else MidnightMuted, label = "favoriteColor")
    val playScale by animateFloatAsState(if (isPlaying) 1.06f else 1f, label = "playScale")

    Column(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(MidnightBackground, Color(0xFF180D29), MidnightBackground)))) {
        MusicFlowTopBar(title = "Сейчас играет", onBack = onBackClick)
        if (current == null) {
            Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                MusicArtwork(imageUrl = "", size = 132.dp)
                Spacer(Modifier.height(18.dp))
                Text("Выберите композицию", style = MaterialTheme.typography.titleLarge)
                Text("Плеер готов к воспроизведению", color = MidnightMuted)
            }
        } else {
            BoxWithConstraints(Modifier.fillMaxSize().padding(horizontal = 22.dp, vertical = 8.dp)) {
                val landscape = maxWidth > maxHeight
                val artwork: @Composable () -> Unit = {
                    Box(Modifier.fillMaxWidth().aspectRatio(1f).shadow(24.dp, RoundedCornerShape(26.dp)).clip(RoundedCornerShape(26.dp)).background(Brush.linearGradient(listOf(NeonPurple.copy(alpha = .5f), NeonPink.copy(alpha = .25f), MidnightCard))).border(BorderStroke(1.dp, NeonPink.copy(alpha = .7f)), RoundedCornerShape(26.dp)), contentAlignment = Alignment.Center) {
                        if (current.imageUrl.isNotBlank()) AsyncImage(model = current.imageUrl, contentDescription = "Обложка ${current.title}", modifier = Modifier.fillMaxSize().padding(5.dp).clip(RoundedCornerShape(22.dp)), contentScale = ContentScale.Crop) else MusicArtwork("", size = 180.dp)
                    }
                }
                val controls: @Composable () -> Unit = {
                    Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                        Spacer(Modifier.height(18.dp))
                        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                Text(current.title, style = MaterialTheme.typography.headlineSmall, maxLines = 2)
                                Text(current.artist, color = MidnightMuted, maxLines = 1)
                            }
                            IconButton(onClick = { scope.launch { if (isFavorite) favoritesViewModel.deleteTrack(current) else favoritesViewModel.addTrack(current) } }) {
                                Icon(if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder, contentDescription = if (isFavorite) "Убрать из избранного" else "Добавить в избранное", tint = favoriteColor, modifier = Modifier.size(30.dp))
                            }
                        }
                        Slider(value = progress.coerceIn(0f, 1f), onValueChange = PlayerManager::seekToProgress, modifier = Modifier.fillMaxWidth(), colors = SliderDefaults.colors(thumbColor = NeonPink, activeTrackColor = NeonPink, inactiveTrackColor = NeonPurple.copy(alpha = .24f), activeTickColor = NeonPink, inactiveTickColor = NeonPurple.copy(alpha = .18f)))
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { Text(position, color = MidnightMuted); Text(duration, color = MidnightMuted) }
                        Spacer(Modifier.height(12.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            CyberControlButton(icon = Icons.Default.SkipPrevious, description = "Предыдущий", onClick = PlayerManager::playPrevious)
                            CyberControlButton(icon = Icons.Default.Stop, description = "Стоп", onClick = PlayerManager::stop)
                            Surface(modifier = Modifier.size((68 * playScale).dp), shape = CircleShape, color = Color.Transparent, border = BorderStroke(1.dp, NeonPink), shadowElevation = 18.dp) {
                                IconButton(onClick = PlayerManager::togglePlayPause, modifier = Modifier.fillMaxSize().background(Brush.linearGradient(listOf(NeonPink, NeonPurple)), CircleShape)) { Icon(if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow, contentDescription = if (isPlaying) "Пауза" else "Воспроизвести", tint = Color.White, modifier = Modifier.size(36.dp)) }
                            }
                            CyberControlButton(icon = Icons.Default.SkipNext, description = "Следующий", onClick = PlayerManager::playNext)
                        }
                    }
                }
                if (landscape) Row(Modifier.fillMaxSize(), horizontalArrangement = Arrangement.spacedBy(24.dp), verticalAlignment = Alignment.CenterVertically) { Box(Modifier.weight(1f).fillMaxHeight(), contentAlignment = Alignment.Center) { artwork() }; Box(Modifier.weight(1f).fillMaxHeight(), contentAlignment = Alignment.Center) { controls() } } else Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) { artwork(); controls() }
            }
        }
    }
}

@Composable
private fun CyberControlButton(icon: androidx.compose.ui.graphics.vector.ImageVector, description: String, onClick: () -> Unit) {
    Surface(modifier = Modifier.size(48.dp), shape = CircleShape, color = NeonBlue.copy(alpha = .08f), border = BorderStroke(1.dp, NeonBlue.copy(alpha = .45f))) {
        IconButton(onClick = onClick) { Icon(icon, contentDescription = description, tint = NeonBlue, modifier = Modifier.size(25.dp)) }
    }
}
