package com.example.musicflowplus.presentation.screens.history

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.musicflowplus.presentation.components.MusicFlowEmptyState
import com.example.musicflowplus.presentation.components.MusicFlowSearchField
import com.example.musicflowplus.presentation.components.MusicFlowSectionHeader
import com.example.musicflowplus.presentation.components.MusicFlowTopBar
import com.example.musicflowplus.presentation.components.MusicFlowTrackRow
import com.example.musicflowplus.presentation.player.PlayerManager

@Composable
fun PremiumHistoryScreen(onOpenDrawer: () -> Unit, onTrackClick: () -> Unit, viewModel: HistoryViewModel = hiltViewModel()) {
    val entries by viewModel.history.collectAsState()
    val query by viewModel.searchQuery.collectAsState()
    val hasHistory by viewModel.hasHistory.collectAsState()
    var showClear by remember { mutableStateOf(false) }
    if (showClear) AlertDialog(onDismissRequest = { showClear = false }, title = { Text("Очистить историю?") }, text = { Text("Все записи о прослушивании будут удалены.") }, confirmButton = { TextButton(onClick = { viewModel.clearHistory(); showClear = false }) { Text("Очистить") } }, dismissButton = { TextButton(onClick = { showClear = false }) { Text("Отмена") } })
    Column(Modifier.fillMaxSize()) {
        MusicFlowTopBar(title = "История", onMenu = onOpenDrawer, action = if (hasHistory) ({ androidx.compose.material3.IconButton(onClick = { showClear = true }) { Icon(Icons.Default.DeleteSweep, contentDescription = "Очистить историю") } }) else null)
        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp), contentPadding = PaddingValues(bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            item { MusicFlowSearchField(value = query, onValueChange = viewModel::updateSearchQuery, placeholder = "Поиск по истории") }
            item { MusicFlowSectionHeader("Недавно прослушанные", if (entries.isEmpty()) "Здесь появятся ваши треки" else "${entries.size} записей") }
            if (entries.isEmpty()) item { MusicFlowEmptyState(if (query.isBlank()) "История пока пуста" else "Ничего не найдено", "Включите любую композицию, и она появится здесь.", icon = { Icon(Icons.Default.History, contentDescription = null) }) }
            items(entries, key = { it.historyId }) { entry -> MusicFlowTrackRow(track = entry.toTrack(), onClick = { PlayerManager.play(entry.toTrack()); onTrackClick() }, onDelete = { viewModel.deleteHistoryEntry(entry.historyId) }, onPlay = { PlayerManager.play(entry.toTrack()); onTrackClick() }) }
        }
    }
}
