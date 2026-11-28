package com.example.musicflowplus.domain

import com.example.musicflowplus.domain.model.HistoryEntry
import com.example.musicflowplus.domain.usecase.SearchHistoryUseCase
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotSame
import org.junit.Test

class SearchHistoryUseCaseTest {

    private val entries = listOf(
        historyEntry(1L, "Midnight City", "M83"),
        historyEntry(2L, "Огни", "Мумий Тролль"),
        historyEntry(3L, "Midnight City", "M83")
    )

    @Test
    fun search_matchesTitleIgnoringCase() {
        val result = SearchHistoryUseCase()(entries, "MIDNIGHT")

        assertEquals(listOf(entries[0], entries[2]), result)
    }

    @Test
    fun search_matchesArtistIgnoringCase() {
        val result = SearchHistoryUseCase()(entries, "мумий")

        assertEquals(listOf(entries[1]), result)
    }

    @Test
    fun search_trimsQuery() {
        val result = SearchHistoryUseCase()(entries, "  огни  ")

        assertEquals(listOf(entries[1]), result)
    }

    @Test
    fun search_emptyQueryReturnsAllEntriesInOriginalOrder() {
        val result = SearchHistoryUseCase()(entries, "   ")

        assertEquals(entries, result)
        assertEquals(listOf(1L, 2L, 3L), result.map { it.historyId })
    }

    @Test
    fun search_noMatchesReturnsEmptyList() {
        val result = SearchHistoryUseCase()(entries, "неизвестный трек")

        assertEquals(emptyList<HistoryEntry>(), result)
    }

    @Test
    fun search_preservesRepeatedListeningsAndDoesNotMutateSource() {
        val source = entries.toMutableList()

        val result = SearchHistoryUseCase()(source, "midnight")

        assertEquals(2, result.size)
        assertEquals(listOf(1L, 3L), result.map { it.historyId })
        assertEquals(entries, source)
        assertNotSame(source, result)
    }

    private fun historyEntry(
        historyId: Long,
        title: String,
        artist: String
    ) = HistoryEntry(
        historyId = historyId,
        trackId = "track-$historyId",
        title = title,
        artist = artist,
        listenedAt = historyId
    )
}
