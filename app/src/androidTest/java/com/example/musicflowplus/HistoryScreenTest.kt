package com.example.musicflowplus

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.musicflowplus.domain.model.HistoryEntry
import com.example.musicflowplus.domain.repository.HistoryRepository
import com.example.musicflowplus.domain.usecase.ClearHistoryUseCase
import com.example.musicflowplus.domain.usecase.DeleteHistoryEntryUseCase
import com.example.musicflowplus.domain.usecase.GetHistoryEntriesUseCase
import com.example.musicflowplus.presentation.screens.history.HistoryScreen
import com.example.musicflowplus.presentation.screens.history.HistoryViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class HistoryScreenTest {

    @get:Rule
    val composeRule = createComposeRule()

    private lateinit var repository: FakeHistoryRepository
    private lateinit var viewModel: HistoryViewModel

    @Before
    fun setUp() {
        repository = FakeHistoryRepository(
            listOf(
                HistoryEntry(
                    historyId = 1L,
                    trackId = "track-1",
                    title = "Тестовый трек",
                    artist = "Тестовый исполнитель",
                    listenedAt = 1_000L
                )
            )
        )
        viewModel = HistoryViewModel(
            getHistoryEntriesUseCase = GetHistoryEntriesUseCase(repository),
            deleteHistoryEntryUseCase = DeleteHistoryEntryUseCase(repository),
            clearHistoryUseCase = ClearHistoryUseCase(repository)
        )
        composeRule.setContent {
            MaterialTheme {
                HistoryScreen(
                    onOpenDrawer = {},
                    onTrackClick = {},
                    viewModel = viewModel
                )
            }
        }
    }

    @Test
    fun historyScreen_displaysTrackTitleAndArtist() {
        composeRule.onNodeWithText("Тестовый трек").assertIsDisplayed()
        composeRule.onNodeWithText("Тестовый исполнитель").assertIsDisplayed()
    }

    @Test
    fun historyScreen_cancelClearDialog_keepsHistoryVisible() {
        composeRule.onNodeWithText("Очистить историю").performClick()
        composeRule.onNodeWithText("Очистить историю?").assertIsDisplayed()

        composeRule.onNodeWithText("Отмена").performClick()

        composeRule.onAllNodesWithText("Очистить историю?").assertCountEquals(0)
        composeRule.onNodeWithText("Тестовый трек").assertIsDisplayed()
    }

    private class FakeHistoryRepository(initialEntries: List<HistoryEntry>) : HistoryRepository {
        private val entries = MutableStateFlow(initialEntries)

        override fun observeHistory(): Flow<List<HistoryEntry>> = entries

        override suspend fun addHistoryEntry(entry: HistoryEntry) {
            entries.value = entries.value + entry
        }

        override suspend fun deleteHistoryEntry(historyId: Long) {
            entries.value = entries.value.filterNot { it.historyId == historyId }
        }

        override suspend fun clearHistory() {
            entries.value = emptyList()
        }
    }
}
