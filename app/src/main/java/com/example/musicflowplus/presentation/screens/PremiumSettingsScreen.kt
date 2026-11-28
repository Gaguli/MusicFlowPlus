package com.example.musicflowplus.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.musicflowplus.presentation.components.MusicFlowCard
import com.example.musicflowplus.presentation.components.MusicFlowTopBar

@Composable
fun PremiumSettingsScreen(onOpenDrawer: () -> Unit) {
    Column(Modifier.fillMaxSize()) {
        MusicFlowTopBar(title = "Настройки", onMenu = onOpenDrawer)
        Column(Modifier.padding(horizontal = 20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            MusicFlowCard {
                Icon(Icons.Default.DarkMode, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Column(Modifier.padding(start = 14.dp)) {
                    Text("Тёмная тема", style = MaterialTheme.typography.titleMedium)
                    Text("Midnight Blue включена по умолчанию", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            MusicFlowCard {
                Icon(Icons.Default.Info, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Column(Modifier.padding(start = 14.dp)) {
                    Text("MusicFlow+", style = MaterialTheme.typography.titleMedium)
                    Text("Локальная музыка, онлайн-поиск и история прослушиваний", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}
