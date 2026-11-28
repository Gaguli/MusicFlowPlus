package com.example.musicflowplus.presentation.screens.online

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.musicflowplus.presentation.components.MusicFlowEmptyState
import com.example.musicflowplus.presentation.components.MusicFlowSearchField
import com.example.musicflowplus.presentation.components.MusicFlowSectionHeader
import com.example.musicflowplus.presentation.components.MusicFlowTopBar
import com.example.musicflowplus.presentation.components.MusicFlowTrackRow
import com.example.musicflowplus.presentation.player.PlayerManager
import kotlinx.coroutines.launch

@Composable
fun PremiumOnlineScreen(onOpenDrawer: () -> Unit, onTrackClick: () -> Unit, viewModel: OnlineViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsState()
    val focus = LocalFocusManager.current
    val scope = rememberCoroutineScope()
    Column(Modifier.fillMaxSize()) {
        MusicFlowTopBar(title = "Онлайн музыка", onMenu = onOpenDrawer)
        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp), contentPadding = PaddingValues(bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            item { MusicFlowSearchField(value = state.query, onValueChange = viewModel::onQueryChanged, placeholder = "Найти исполнителя или трек", onSearch = viewModel::search) }
            item { MusicFlowSectionHeader("Открыть каталог", "Поиск по реальным онлайн-данным") }
            item { androidx.compose.material3.Button(onClick = { focus.clearFocus(); viewModel.search() }, modifier = Modifier.fillMaxSize()) { Text("Найти музыку") } }
            if (state.isLoading) item { androidx.compose.foundation.layout.Box(Modifier.fillMaxSize().padding(36.dp), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = MaterialTheme.colorScheme.primary) } }
            state.errorMessage?.let { message -> item { if (state.tracks.isEmpty()) MusicFlowEmptyState(title = message, message = "Проверьте запрос или подключение к интернету.", icon = { Icon(Icons.Default.Cloud, contentDescription = null, tint = MaterialTheme.colorScheme.primary) }) else Text(message, color = MaterialTheme.colorScheme.error) } }
            if (!state.isLoading && state.errorMessage == null && state.tracks.isEmpty()) item { MusicFlowEmptyState("Начните поиск", "Введите название композиции или исполнителя.", icon = { Icon(Icons.Default.Cloud, contentDescription = null, tint = MaterialTheme.colorScheme.primary) }) }
            itemsIndexed(state.tracks, key = { _, track -> track.id }) { index, track ->
                MusicFlowTrackRow(track = track, onClick = { PlayerManager.playPlaylist(state.tracks, index); onTrackClick() }, onFavorite = { scope.launch { viewModel.addFavorite(track) } }, onPlay = { PlayerManager.playPlaylist(state.tracks, index); onTrackClick() })
            }
        }
    }
}
