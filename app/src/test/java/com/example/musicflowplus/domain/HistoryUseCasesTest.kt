package com.example.musicflowplus.domain

import com.example.musicflowplus.domain.model.HistoryEntry
import com.example.musicflowplus.domain.model.Track
import com.example.musicflowplus.domain.repository.HistoryRepository
import com.example.musicflowplus.domain.usecase.AddHistoryEntryUseCase
import com.example.musicflowplus.domain.usecase.ClearHistoryUseCase
import com.example.musicflowplus.domain.usecase.DeleteHistoryEntryUseCase
import com.example.musicflowplus.domain.usecase.GetHistoryEntriesUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class HistoryUseCasesTest {

    @Test
    fun addHistoryEntry_savesTrackAsHistoryEntry() = runBlocking {
        val repository = FakeHistoryRepository()
        val track = track(id = "track-1", title = "Song", artist = "Artist")

        AddHistoryEntryUseCase(repository)(track)

        val saved = repository.entries.value.single()
        assertEquals(track.id, saved.trackId)
        assertEquals(track.title, saved.title)
        assertEquals(track.artist, saved.artist)
        assertTrue(saved.listenedAt > 0)
    }

    @Test
    fun getHistoryEntries_returnsRepositoryFlow() = runBlocking {
        val repository = FakeHistoryRepository()
        val expected = historyEntry(historyId = 7L)
        repository.entries.value = listOf(expected)

        val actual = GetHistoryEntriesUseCase(repository)().first()

        assertEquals(listOf(expected), actual)
    }

    @Test
    fun deleteHistoryEntry_delegatesHistoryIdToRepository() = runBlocking {
        val repository = FakeHistoryRepository()
        val useCase = DeleteHistoryEntryUseCase(repository)

        useCase(42L)

        assertEquals(listOf(42L), repository.deletedIds)
    }

    @Test
    fun clearHistory_delegatesToRepository() = runBlocking {
        val repository = FakeHistoryRepository()

        ClearHistoryUseCase(repository)()

        assertEquals(1, repository.clearCalls)
    }

    @Test
    fun historyEntry_toTrack_preservesPlaybackData() {
        val entry = historyEntry(
            trackId = "track-9",
            title = "Playback title",
            artist = "Playback artist",
            duration = 123L,
            audioUrl = "https://example.com/audio.mp3",
            imageUrl = "https://example.com/image.jpg"
        )

        val track = entry.toTrack()

        assertEquals(entry.trackId, track.id)
        assertEquals(entry.title, track.title)
        assertEquals(entry.artist, track.artist)
        assertEquals(entry.duration, track.duration)
        assertEquals(entry.audioUrl, track.audioUrl)
        assertEquals(entry.imageUrl, track.imageUrl)
    }

    private fun track(
        id: String,
        title: String,
        artist: String
    ) = Track(
        id = id,
        title = title,
        artist = artist,
        duration = 180_000L,
        audioUrl = "audio-url",
        imageUrl = "image-url"
    )

    private fun historyEntry(
        historyId: Long = 1L,
        trackId: String = "track-1",
        title: String = "Title",
        artist: String = "Artist",
        duration: Long = 180_000L,
        audioUrl: String = "audio-url",
        imageUrl: String = "image-url"
    ) = HistoryEntry(
        historyId = historyId,
        trackId = trackId,
        title = title,
        artist = artist,
        duration = duration,
        audioUrl = audioUrl,
        imageUrl = imageUrl,
        listenedAt = 1_000L
    )

    private class FakeHistoryRepository : HistoryRepository {
        val entries = MutableStateFlow<List<HistoryEntry>>(emptyList())
        val deletedIds = mutableListOf<Long>()
        var clearCalls = 0

        override fun observeHistory(): Flow<List<HistoryEntry>> = entries

        override suspend fun addHistoryEntry(entry: HistoryEntry) {
            entries.value = entries.value + entry.copy(historyId = entries.value.size + 1L)
        }

        override suspend fun deleteHistoryEntry(historyId: Long) {
            deletedIds += historyId
            entries.value = entries.value.filterNot { it.historyId == historyId }
        }

        override suspend fun clearHistory() {
            clearCalls++
            entries.value = emptyList()
        }
    }
}
