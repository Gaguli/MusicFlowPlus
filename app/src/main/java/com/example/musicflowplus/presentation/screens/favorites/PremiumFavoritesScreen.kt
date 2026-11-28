package com.example.musicflowplus.presentation.screens.favorites

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.musicflowplus.presentation.components.MusicFlowEmptyState
import com.example.musicflowplus.presentation.components.MusicFlowSectionHeader
import com.example.musicflowplus.presentation.components.MusicFlowTopBar
import com.example.musicflowplus.presentation.components.MusicFlowTrackRow
import com.example.musicflowplus.presentation.player.PlayerManager

@Composable
fun PremiumFavoritesScreen(onOpenDrawer: () -> Unit, onTrackClick: () -> Unit, viewModel: FavoritesViewModel = hiltViewModel()) {
    val tracks by viewModel.favoriteTracks.collectAsState()
    Column(Modifier.fillMaxSize()) {
        MusicFlowTopBar(title = "Избранное", onMenu = onOpenDrawer)
        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp), contentPadding = PaddingValues(bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            item { MusicFlowSectionHeader("Сохранённые треки", if (tracks.isEmpty()) "Ваша личная коллекция" else "${tracks.size} композиций") }
            if (tracks.isEmpty()) item { MusicFlowEmptyState("Избранное пока пусто", "Сохраняйте любимые композиции, чтобы быстро вернуться к ним.", icon = { Icon(Icons.Default.Favorite, contentDescription = null) }) }
            itemsIndexed(tracks, key = { _, track -> track.id }) { index, track -> MusicFlowTrackRow(track = track, onClick = { PlayerManager.playPlaylist(tracks, index); onTrackClick() }, onFavorite = { viewModel.deleteTrack(track) }, onDelete = { viewModel.deleteTrack(track) }, onPlay = { PlayerManager.playPlaylist(tracks, index); onTrackClick() }) }
        }
    }
}
