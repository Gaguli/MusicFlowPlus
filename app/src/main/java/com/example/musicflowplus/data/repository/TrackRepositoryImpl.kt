package com.example.musicflowplus.data.repository

import com.example.musicflowplus.data.local.FavoriteTrackEntity
import com.example.musicflowplus.data.local.TrackDao
import com.example.musicflowplus.domain.model.Track
import com.example.musicflowplus.domain.repository.TrackRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TrackRepositoryImpl(private val trackDao: TrackDao) : TrackRepository {
    override fun observeFavoriteTracks(): Flow<List<Track>> =
        trackDao.observeFavoriteTracks().map { tracks -> tracks.map { it.toDomain() } }

    override suspend fun addFavoriteTrack(track: Track) {
        trackDao.addFavoriteTrack(
            FavoriteTrackEntity(track.id, track.title, track.artist, track.duration, track.audioUrl, track.imageUrl)
        )
    }

    override suspend fun deleteFavoriteTrack(track: Track) = trackDao.deleteFavoriteTrackById(track.id)

    private fun FavoriteTrackEntity.toDomain() = Track(id, title, artist, duration, audioUrl, imageUrl, true)
}
