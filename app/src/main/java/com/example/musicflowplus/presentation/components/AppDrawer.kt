package com.example.musicflowplus.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.musicflowplus.presentation.navigation.Screen
import com.example.musicflowplus.ui.theme.MidnightBlue
import com.example.musicflowplus.ui.theme.MidnightMuted

@Composable
fun AppDrawer(onNavigate: (Screen) -> Unit, currentRoute: String? = null) {
    ModalDrawerSheet(modifier = Modifier.fillMaxWidth(.86f), drawerContainerColor = androidx.compose.material3.MaterialTheme.colorScheme.surface) {
        Column(modifier = Modifier.padding(horizontal = 18.dp, vertical = 26.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Icon(Icons.Default.MusicNote, contentDescription = null, tint = MidnightBlue, modifier = Modifier.size(34.dp))
                Column {
                    Text("MusicFlow+", style = androidx.compose.material3.MaterialTheme.typography.headlineSmall)
                    Text("Midnight Blue", style = androidx.compose.material3.MaterialTheme.typography.bodyMedium, color = MidnightMuted)
                }
            }
            Spacer(Modifier.height(26.dp))
            HorizontalDivider(color = com.example.musicflowplus.ui.theme.MidnightDivider)
            Spacer(Modifier.height(14.dp))
            DrawerItem("Моя музыка", Icons.Default.Home, Screen.Home, currentRoute, onNavigate)
            DrawerItem("Плеер", Icons.Default.MusicNote, Screen.Player, currentRoute, onNavigate)
            DrawerItem("Избранное", Icons.Default.FavoriteBorder, Screen.Favorites, currentRoute, onNavigate)
            DrawerItem("Онлайн музыка", Icons.Default.Wifi, Screen.Online, currentRoute, onNavigate)
            DrawerItem("История", Icons.Default.History, Screen.History, currentRoute, onNavigate)
            DrawerItem("Настройки", Icons.Default.Settings, Screen.Settings, currentRoute, onNavigate)
        }
    }
}

@Composable
private fun DrawerItem(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, screen: Screen, currentRoute: String?, onNavigate: (Screen) -> Unit) {
    NavigationDrawerItem(
        label = { Text(title) },
        icon = { Icon(icon, contentDescription = title) },
        selected = currentRoute == screen.route,
        onClick = { onNavigate(screen) },
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp)
    )
}
