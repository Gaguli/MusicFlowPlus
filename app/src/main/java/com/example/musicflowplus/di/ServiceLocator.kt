package com.example.musicflowplus.di

import android.content.Context

import com.example.musicflowplus.data.local.MusicFlowDatabase
import com.example.musicflowplus.data.repository.HistoryRepositoryImpl
import com.example.musicflowplus.data.repository.TrackRepositoryImpl

import com.example.musicflowplus.domain.repository.HistoryRepository
import com.example.musicflowplus.domain.repository.TrackRepository

import com.example.musicflowplus.domain.usecase.AddFavoriteTrackUseCase
import com.example.musicflowplus.domain.usecase.DeleteFavoriteTrackUseCase
import com.example.musicflowplus.domain.usecase.GetFavoriteTracksUseCase

import com.example.musicflowplus.domain.usecase.AddHistoryEntryUseCase
import com.example.musicflowplus.domain.usecase.GetHistoryEntriesUseCase
import com.example.musicflowplus.domain.usecase.DeleteHistoryEntryUseCase
import com.example.musicflowplus.domain.usecase.ClearHistoryUseCase

object ServiceLocator {

    // ==============================
    // ИЗБРАННОЕ
    // ==============================

    private lateinit var trackRepository: TrackRepository
    lateinit var getFavoriteTracksUseCase: GetFavoriteTracksUseCase
        private set
    lateinit var addFavoriteTrackUseCase: AddFavoriteTrackUseCase
        private set
    lateinit var deleteFavoriteTrackUseCase: DeleteFavoriteTrackUseCase
        private set


    // ==============================
    // ИСТОРИЯ ПРОСЛУШИВАНИЙ
    // ==============================

    private lateinit var historyRepository: HistoryRepository

    lateinit var addHistoryEntryUseCase: AddHistoryEntryUseCase
        private set

    lateinit var getHistoryEntriesUseCase: GetHistoryEntriesUseCase
        private set

    lateinit var deleteHistoryEntryUseCase: DeleteHistoryEntryUseCase
        private set

    lateinit var clearHistoryUseCase: ClearHistoryUseCase
        private set


    // ==============================
    // ИНИЦИАЛИЗАЦИЯ
    // ==============================

    @Synchronized
    fun initialize(context: Context) {

        if (::historyRepository.isInitialized) {
            return
        }

        val database = MusicFlowDatabase.getInstance(
            context.applicationContext
        )

        val trackDao = database.trackDao()

        trackRepository = TrackRepositoryImpl(trackDao)
        getFavoriteTracksUseCase = GetFavoriteTracksUseCase(trackRepository)
        addFavoriteTrackUseCase = AddFavoriteTrackUseCase(trackRepository)
        deleteFavoriteTrackUseCase = DeleteFavoriteTrackUseCase(trackRepository)

        historyRepository = HistoryRepositoryImpl(trackDao)

        addHistoryEntryUseCase =
            AddHistoryEntryUseCase(historyRepository)

        getHistoryEntriesUseCase =
            GetHistoryEntriesUseCase(historyRepository)

        deleteHistoryEntryUseCase =
            DeleteHistoryEntryUseCase(historyRepository)

        clearHistoryUseCase =
            ClearHistoryUseCase(historyRepository)
    }
}