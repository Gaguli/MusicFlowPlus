package com.example.musicflowplus

import android.content.Context
import android.os.SystemClock
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.platform.app.InstrumentationRegistry
import com.example.musicflowplus.data.local.MusicFlowDatabase
import com.example.musicflowplus.data.repository.HistoryRepositoryImpl
import com.example.musicflowplus.domain.model.Track
import com.example.musicflowplus.domain.usecase.AddHistoryEntryUseCase
import com.example.musicflowplus.domain.usecase.ClearHistoryUseCase
import com.example.musicflowplus.domain.usecase.DeleteHistoryEntryUseCase
import com.example.musicflowplus.domain.usecase.GetHistoryEntriesUseCase
import com.example.musicflowplus.presentation.screens.history.HistoryViewModel
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class HistoryIntegrationTest {

    private lateinit var database: MusicFlowDatabase
    private lateinit var addHistoryEntry: AddHistoryEntryUseCase
    private lateinit var deleteHistoryEntry: DeleteHistoryEntryUseCase
    private lateinit var clearHistory: ClearHistoryUseCase
    private lateinit var viewModel: HistoryViewModel

    @Before
    fun setUp() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = Room.inMemoryDatabaseBuilder(
            context,
            MusicFlowDatabase::class.java
        ).build()
        val repository = HistoryRepositoryImpl(database.trackDao())
        addHistoryEntry = AddHistoryEntryUseCase(repository)
        deleteHistoryEntry = DeleteHistoryEntryUseCase(repository)
        clearHistory = ClearHistoryUseCase(repository)
        viewModel = HistoryViewModel(
            getHistoryEntriesUseCase = GetHistoryEntriesUseCase(repository),
            deleteHistoryEntryUseCase = deleteHistoryEntry,
            clearHistoryUseCase = clearHistory
        )
        idle()
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun addHistoryEntry_updatesRoomAndViewModel() = runBlocking {
        addHistoryEntry(track("track-1", "First song", "First artist"))
        awaitHistorySize(1)

        assertEquals(1, viewModel.history.value.size)
        assertEquals("First song", viewModel.history.value.single().title)
        assertEquals("First artist", viewModel.history.value.single().artist)
    }

    @Test
    fun deleteHistoryEntry_updatesRoomAndViewModel() = runBlocking {
        addHistoryEntry(track("track-1", "Song to delete", "Artist"))
        awaitHistorySize(1)
        val historyId = viewModel.history.value.single().historyId

        deleteHistoryEntry(historyId)
        awaitHistorySize(0)

        assertEquals(emptyList<Any>(), viewModel.history.value)
    }

    @Test
    fun clearHistory_updatesRoomAndViewModel() = runBlocking {
        addHistoryEntry(track("track-1", "First", "Artist"))
        addHistoryEntry(track("track-2", "Second", "Artist"))
        awaitHistorySize(2)

        clearHistory()
        awaitHistorySize(0)

        assertEquals(emptyList<Any>(), viewModel.history.value)
    }

    private fun idle() {
        InstrumentationRegistry.getInstrumentation().waitForIdleSync()
    }

    private fun awaitHistorySize(expectedSize: Int) {
        repeat(100) {
            idle()
            if (viewModel.history.value.size == expectedSize) {
                return
            }
            SystemClock.sleep(50L)
        }
        assertEquals(expectedSize, viewModel.history.value.size)
    }

    private fun track(id: String, title: String, artist: String) = Track(
        id = id,
        title = title,
        artist = artist,
        duration = 180_000L,
        audioUrl = "audio-url",
        imageUrl = "image-url"
    )
}
