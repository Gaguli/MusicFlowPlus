package com.example.musicflowplus.presentation.screens.player

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.musicflowplus.presentation.components.MusicArtwork
import com.example.musicflowplus.presentation.components.MusicFlowTopBar
import com.example.musicflowplus.presentation.screens.favorites.FavoritesViewModel
import com.example.musicflowplus.presentation.player.PlayerManager
import kotlinx.coroutines.launch

@Composable
fun PremiumPlayerScreen(onBackClick: () -> Unit, favoritesViewModel: FavoritesViewModel = hiltViewModel()) {
    val track by PlayerManager.currentTrack.collectAsState()
    val isPlaying by PlayerManager.isPlaying.collectAsState()
    val progress by PlayerManager.progress.collectAsState()
    val position by PlayerManager.positionText.collectAsState()
    val duration by PlayerManager.durationText.collectAsState()
    val scope = rememberCoroutineScope()
    val current = track

    Column(Modifier.fillMaxSize()) {
        MusicFlowTopBar(title = "Сейчас играет", onBack = onBackClick)
        if (current == null) {
            Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                MusicArtwork(imageUrl = "", size = 120.dp)
                Spacer(Modifier.height(16.dp))
                Text("Выберите композицию", style = MaterialTheme.typography.titleLarge)
                Text("Плеер готов к воспроизведению", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        } else {
            BoxWithConstraints(Modifier.fillMaxSize().padding(horizontal = 24.dp, vertical = 8.dp)) {
                val landscape = maxWidth > maxHeight
                val artwork: @Composable () -> Unit = {
                    androidx.compose.foundation.layout.Box(Modifier.clip(RoundedCornerShape(24.dp)).fillMaxWidth().then(if (landscape) Modifier.fillMaxHeight() else Modifier.height(300.dp))) {
                        if (current.imageUrl.isNotBlank()) AsyncImage(model = current.imageUrl, contentDescription = "Обложка ${current.title}", modifier = Modifier.fillMaxSize(), contentScale = androidx.compose.ui.layout.ContentScale.Crop) else MusicArtwork("", Modifier.align(Alignment.Center), size = 180.dp)
                    }
                }
                val controls: @Composable () -> Unit = {
                    Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                        Spacer(Modifier.height(18.dp))
                        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                Text(current.title, style = MaterialTheme.typography.headlineSmall, maxLines = 2)
                                Text(current.artist, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            IconButton(onClick = { scope.launch { favoritesViewModel.addTrack(current) } }) { Icon(if (current.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder, contentDescription = "Избранное", tint = MaterialTheme.colorScheme.primary) }
                        }
                        Slider(value = progress.coerceIn(0f, 1f), onValueChange = PlayerManager::seekToProgress, modifier = Modifier.fillMaxWidth())
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { Text(position, color = MaterialTheme.colorScheme.onSurfaceVariant); Text(duration, color = MaterialTheme.colorScheme.onSurfaceVariant) }
                        Spacer(Modifier.height(10.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(28.dp), verticalAlignment = Alignment.CenterVertically) {
                            IconButton(onClick = PlayerManager::playPrevious) { Icon(Icons.Default.SkipPrevious, contentDescription = "Предыдущий", modifier = Modifier.size(34.dp)) }
                            IconButton(onClick = PlayerManager::togglePlayPause, modifier = Modifier.size(68.dp).clip(androidx.compose.foundation.shape.CircleShape).then(Modifier)) { androidx.compose.foundation.layout.Box(Modifier.fillMaxSize().clip(androidx.compose.foundation.shape.CircleShape), contentAlignment = Alignment.Center) { Icon(if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow, contentDescription = if (isPlaying) "Пауза" else "Воспроизвести", tint = Color.White, modifier = Modifier.size(38.dp)) } }
                            IconButton(onClick = PlayerManager::playNext) { Icon(Icons.Default.SkipNext, contentDescription = "Следующий", modifier = Modifier.size(34.dp)) }
                        }
                    }
                }
                if (landscape) Row(Modifier.fillMaxSize(), horizontalArrangement = Arrangement.spacedBy(24.dp)) { androidx.compose.foundation.layout.Box(Modifier.weight(1f).fillMaxHeight()) { artwork() }; androidx.compose.foundation.layout.Box(Modifier.weight(1f).fillMaxHeight(), contentAlignment = Alignment.Center) { controls() } } else Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) { artwork(); controls() }
            }
        }
    }
}
