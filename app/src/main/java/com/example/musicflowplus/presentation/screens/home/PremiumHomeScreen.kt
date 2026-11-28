package com.example.musicflowplus.presentation.screens.home

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.musicflowplus.domain.model.Track
import com.example.musicflowplus.presentation.components.MusicFlowEmptyState
import com.example.musicflowplus.presentation.components.MusicFlowGradientButton
import com.example.musicflowplus.presentation.components.MusicFlowSearchField
import com.example.musicflowplus.presentation.components.MusicFlowSectionHeader
import com.example.musicflowplus.presentation.components.MusicFlowTopBar
import com.example.musicflowplus.presentation.components.MusicFlowTrackRow
import com.example.musicflowplus.presentation.player.PlayerManager
import kotlinx.coroutines.launch

@Composable
fun PremiumHomeScreen(onOpenDrawer: () -> Unit, onTrackClick: (Track) -> Unit, onOnlineClick: () -> Unit, viewModel: HomeViewModel = hiltViewModel()) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsState()
    val focusManager = LocalFocusManager.current
    val scope = rememberCoroutineScope()
    val permission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) Manifest.permission.READ_MEDIA_AUDIO else Manifest.permission.READ_EXTERNAL_STORAGE
    var permissionGranted by remember { mutableStateOf(ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED) }
    val permissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        permissionGranted = granted
        if (granted) viewModel.loadLocalTracks(context)
    }
    LaunchedEffect(permissionGranted) { if (permissionGranted) viewModel.loadLocalTracks(context) }

    Column(modifier = Modifier.fillMaxSize().imePadding()) {
        MusicFlowTopBar(title = "MusicFlow+", onMenu = onOpenDrawer, action = { IconButton(onClick = { viewModel.loadLocalTracks(context) }) { Icon(Icons.Default.Refresh, contentDescription = "Обновить музыку") } })
        LazyColumn(modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp), contentPadding = PaddingValues(bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            item { MusicFlowSearchField(value = uiState.searchQuery, onValueChange = viewModel::onSearchChanged, placeholder = "Найти в моей музыке", modifier = Modifier.padding(top = 4.dp)) }
            if (!permissionGranted) item { MusicFlowGradientButton(text = "Разрешить доступ к музыке", icon = { Icon(Icons.Default.LibraryMusic, contentDescription = null, tint = MaterialTheme.colorScheme.onPrimary) }, onClick = { permissionLauncher.launch(permission) }) }
            item { MusicFlowSectionHeader(title = "Моя музыка", subtitle = if (uiState.tracks.isEmpty()) "Композиции на устройстве" else "${uiState.tracks.size} композиций") }
            if (uiState.isLoading) item { Row(Modifier.fillMaxWidth().padding(24.dp), horizontalArrangement = Arrangement.Center) { CircularProgressIndicator(color = MaterialTheme.colorScheme.primary) } }
            uiState.message?.let { message -> item { Text(message, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodyMedium) } }
            val filtered = uiState.tracks.filter { it.title.contains(uiState.searchQuery, true) || it.artist.contains(uiState.searchQuery, true) }
            if (!uiState.isLoading && filtered.isEmpty()) item { MusicFlowEmptyState(title = "Музыка пока не найдена", message = "Добавьте аудиофайлы на устройство или откройте онлайн-каталог.", icon = { Icon(Icons.Default.LibraryMusic, contentDescription = null, tint = MaterialTheme.colorScheme.primary) }) }
            itemsIndexed(filtered, key = { _, track -> track.id }) { index, track ->
                MusicFlowTrackRow(track = track, onClick = { focusManager.clearFocus(); PlayerManager.playPlaylist(filtered, index); onTrackClick(track) }, onFavorite = { scope.launch { viewModel.addFavorite(track) } }, onPlay = { PlayerManager.playPlaylist(filtered, index); onTrackClick(track) })
            }
            item { MusicFlowGradientButton(text = "Онлайн музыка", icon = { Icon(Icons.Default.Cloud, contentDescription = null, tint = MaterialTheme.colorScheme.onPrimary) }, onClick = onOnlineClick, modifier = Modifier.navigationBarsPadding()) }
        }
    }
}
