package com.example.musicflowplus.domain.usecase

import com.example.musicflowplus.domain.model.HistoryEntry

class SearchHistoryUseCase {

    operator fun invoke(
        entries: List<HistoryEntry>,
        query: String
    ): List<HistoryEntry> = entries
}
