package com.example.musicflowplus.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Album
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.musicflowplus.domain.model.Track
import com.example.musicflowplus.ui.theme.MidnightBlue
import com.example.musicflowplus.ui.theme.MidnightBlueGlow
import com.example.musicflowplus.ui.theme.MidnightCard
import com.example.musicflowplus.ui.theme.MidnightElevated
import com.example.musicflowplus.ui.theme.MidnightMuted
import com.example.musicflowplus.ui.theme.NeonPink
import com.example.musicflowplus.ui.theme.NeonPurple
import com.example.musicflowplus.ui.theme.NeonRed

@Composable
fun MusicFlowCard(content: @Composable RowScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MidnightCard)
    ) {
        Row(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically, content = content)
    }
}

@Composable
fun MusicFlowTopBar(title: String, onMenu: (() -> Unit)? = null, onBack: (() -> Unit)? = null, action: (@Composable () -> Unit)? = null) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = { (onBack ?: onMenu)?.invoke() }, modifier = Modifier.size(44.dp)) {
            Icon(if (onBack != null) Icons.Default.ArrowBack else Icons.Default.Menu, contentDescription = if (onBack != null) "Назад" else "Открыть меню")
        }
        Spacer(Modifier.width(8.dp))
        Text(title, style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
        action?.invoke()
    }
}

@Composable
fun MusicFlowSearchField(value: String, onValueChange: (String) -> Unit, placeholder: String, modifier: Modifier = Modifier, onSearch: (() -> Unit)? = null) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        singleLine = true,
        shape = RoundedCornerShape(16.dp),
        placeholder = { Text(placeholder) },
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Поиск") },
        trailingIcon = if (value.isNotEmpty()) ({ IconButton(onClick = { onValueChange("") }) { Icon(Icons.Default.Clear, contentDescription = "Очистить") } }) else null,
        keyboardActions = androidx.compose.foundation.text.KeyboardActions(onSearch = { onSearch?.invoke() }),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = MidnightCard,
            focusedContainerColor = MidnightElevated,
            unfocusedBorderColor = Color.Transparent,
            focusedBorderColor = MidnightBlue,
            cursorColor = MidnightBlueGlow
        )
    )
}

@Composable
fun MusicArtwork(imageUrl: String, modifier: Modifier = Modifier, size: androidx.compose.ui.unit.Dp = 56.dp, contentDescription: String = "Обложка") {
    Box(modifier = modifier.size(size).clip(RoundedCornerShape(14.dp)).background(Brush.linearGradient(listOf(NeonPurple, MidnightElevated, MidnightCard))), contentAlignment = Alignment.Center) {
        if (imageUrl.isNotBlank()) {
            AsyncImage(model = imageUrl, contentDescription = contentDescription, modifier = Modifier.matchParentSize(), contentScale = ContentScale.Crop)
        } else {
            Icon(Icons.Default.Album, contentDescription = null, tint = Color.White.copy(alpha = .82f), modifier = Modifier.size(size * .42f))
        }
    }
}

@Composable
fun MusicFlowSectionHeader(title: String, subtitle: String? = null, action: (() -> Unit)? = null) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleLarge)
            subtitle?.let { Text(it, style = MaterialTheme.typography.bodyMedium, color = MidnightMuted) }
        }
        action?.let { TextButton(onClick = it) { Text("Все") } }
    }
}

@Composable
fun MusicFlowTrackRow(track: Track, modifier: Modifier = Modifier, isPlaying: Boolean = false, onClick: () -> Unit, onFavorite: (() -> Unit)? = null, onDelete: (() -> Unit)? = null, onPlay: (() -> Unit)? = null) {
    var favoriteState by remember(track.id, track.isFavorite) { mutableStateOf(track.isFavorite) }
    Card(
        modifier = modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = if (isPlaying) MidnightElevated else MidnightCard),
        border = if (isPlaying) androidx.compose.foundation.BorderStroke(1.dp, MidnightBlue.copy(alpha = .7f)) else null
    ) {
        Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            MusicArtwork(track.imageUrl)
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(track.title, style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(track.artist, style = MaterialTheme.typography.bodyMedium, color = MidnightMuted, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            onFavorite?.let { onFavoriteClick ->
                IconButton(onClick = { favoriteState = !favoriteState; onFavoriteClick() }) { Icon(if (favoriteState) Icons.Default.Favorite else Icons.Default.FavoriteBorder, contentDescription = if (favoriteState) "Убрать из избранного" else "Добавить в избранное", tint = if (favoriteState) NeonRed else MidnightMuted) }
            }
            onDelete?.let { delete -> IconButton(onClick = delete) { Icon(Icons.Default.DeleteOutline, contentDescription = "Удалить", tint = MidnightMuted) } }
            IconButton(onClick = onPlay ?: onClick, modifier = Modifier.size(42.dp).clip(CircleShape).background(MidnightBlue)) {
                Icon(if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow, contentDescription = if (isPlaying) "Пауза" else "Воспроизвести", tint = Color.White)
            }
        }
    }
}

@Composable
fun MusicFlowEmptyState(title: String, message: String, icon: @Composable () -> Unit) {
    Column(modifier = Modifier.fillMaxWidth().padding(32.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Box(modifier = Modifier.size(72.dp).clip(CircleShape).background(MidnightCard), contentAlignment = Alignment.Center) { icon() }
        Text(title, style = MaterialTheme.typography.titleLarge)
        Text(message, style = MaterialTheme.typography.bodyMedium, color = MidnightMuted)
    }
}

@Composable
fun MusicFlowGradientButton(text: String, icon: @Composable () -> Unit, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Row(modifier = modifier.fillMaxWidth().clip(RoundedCornerShape(18.dp)).background(Brush.horizontalGradient(listOf(NeonPink, NeonPurple, MidnightBlue))).clickable(onClick = onClick).padding(horizontal = 18.dp, vertical = 15.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
        icon()
        Spacer(Modifier.width(8.dp))
        Text(text, style = MaterialTheme.typography.labelLarge, color = Color.White)
    }
}
