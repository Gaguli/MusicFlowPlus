package com.example.musicflowplus.domain.usecase

import com.example.musicflowplus.domain.model.HistoryEntry

class SearchHistoryUseCase {

    operator fun invoke(
        entries: List<HistoryEntry>,
        query: String
    ): List<HistoryEntry> {
        val normalizedQuery = query.trim()

        return if (normalizedQuery.isEmpty()) {
            entries.toList()
        } else {
            entries.filter { it.matches(normalizedQuery) }
        }
    }

    private fun HistoryEntry.matches(query: String): Boolean {
        return title.contains(query, ignoreCase = true) ||
                artist.contains(query, ignoreCase = true)
    }
}
