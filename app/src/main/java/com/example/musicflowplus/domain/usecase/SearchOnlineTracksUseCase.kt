package com.example.musicflowplus.domain.usecase

import com.example.musicflowplus.BuildConfig
import com.example.musicflowplus.data.remote.JamendoApi
import com.example.musicflowplus.domain.model.Track
import javax.inject.Inject

class SearchOnlineTracksUseCase @Inject constructor(private val api: JamendoApi) {
    suspend operator fun invoke(query: String): List<Track> {
        val clientId = BuildConfig.JAMENDO_CLIENT_ID
        require(clientId.isNotBlank()) { "Jamendo client_id не настроен. Добавьте JAMENDO_CLIENT_ID в gradle.properties." }
        if (query.isBlank()) return emptyList()
        return api.searchTracks(clientId = clientId, query = query.trim()).results.mapNotNull { dto ->
            val id = dto.id ?: return@mapNotNull null
            val audio = dto.audioUrl ?: return@mapNotNull null
            Track(
                id = "jamendo:$id",
                title = dto.name.orEmpty().ifBlank { "Без названия" },
                artist = dto.artistName.orEmpty().ifBlank { "Неизвестный исполнитель" },
                duration = (dto.duration ?: 0L) * 1000L,
                audioUrl = audio,
                imageUrl = dto.imageUrl.orEmpty()
            )
        }
    }
}
