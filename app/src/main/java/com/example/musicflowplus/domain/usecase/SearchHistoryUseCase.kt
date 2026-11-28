package com.example.musicflowplus.domain.usecase

import com.example.musicflowplus.domain.model.HistoryEntry

class SearchHistoryUseCase {

    operator fun invoke(
        entries: List<HistoryEntry>,
        query: String
    ): List<HistoryEntry> {
        val normalizedQuery = query.trim()

        if (normalizedQuery.isEmpty()) {
            return entries.toList()
        }

        return entries.filter { entry ->
            entry.title.contains(normalizedQuery, ignoreCase = true) ||
                    entry.artist.contains(normalizedQuery, ignoreCase = true)
        }
    }
}
