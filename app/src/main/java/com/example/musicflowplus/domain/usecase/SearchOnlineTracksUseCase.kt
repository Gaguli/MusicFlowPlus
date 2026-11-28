package com.example.musicflowplus.domain.usecase

import com.example.musicflowplus.data.remote.MusicSearchApi
import com.example.musicflowplus.domain.model.Track
import javax.inject.Inject

class SearchOnlineTracksUseCase @Inject constructor(private val api: MusicSearchApi) {
    suspend operator fun invoke(query: String): List<Track> {
        if (query.isBlank()) return emptyList()
        return api.searchTracks(query = query.trim()).results.mapNotNull { dto ->
            val id = dto.trackId?.toString() ?: return@mapNotNull null
            val audio = dto.audioUrl ?: return@mapNotNull null
            Track(
                id = "itunes:$id",
                title = dto.trackName.orEmpty().ifBlank { "Без названия" },
                artist = dto.artistName.orEmpty().ifBlank { "Неизвестный исполнитель" },
                duration = dto.duration ?: 0L,
                audioUrl = audio,
                imageUrl = dto.imageUrl.orEmpty()
            )
        }
    }
}
