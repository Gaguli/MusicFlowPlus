package com.example.musicflowplus.presentation.screens.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.musicflowplus.di.ServiceLocator
import com.example.musicflowplus.domain.model.HistoryEntry
import com.example.musicflowplus.domain.usecase.ClearHistoryUseCase
import com.example.musicflowplus.domain.usecase.DeleteHistoryEntryUseCase
import com.example.musicflowplus.domain.usecase.GetHistoryEntriesUseCase
import com.example.musicflowplus.domain.usecase.SearchHistoryUseCase
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HistoryViewModel(
    private val getHistoryEntriesUseCase: GetHistoryEntriesUseCase =
        ServiceLocator.getHistoryEntriesUseCase,
    private val deleteHistoryEntryUseCase: DeleteHistoryEntryUseCase =
        ServiceLocator.deleteHistoryEntryUseCase,
    private val clearHistoryUseCase: ClearHistoryUseCase =
        ServiceLocator.clearHistoryUseCase,
    private val searchHistoryUseCase: SearchHistoryUseCase =
        SearchHistoryUseCase()
) : ViewModel() {

    // Список прослушанных композиций
    private val _allHistory = MutableStateFlow<List<HistoryEntry>>(
        emptyList()
    )

    private val _history = MutableStateFlow<List<HistoryEntry>>(emptyList())

    val history: StateFlow<List<HistoryEntry>> = _history

    private val _searchQuery = MutableStateFlow("")

    val searchQuery: StateFlow<String> = _searchQuery

    private val _hasHistory = MutableStateFlow(false)

    val hasHistory: StateFlow<Boolean> = _hasHistory

    // Индикатор загрузки
    private val _isLoading = MutableStateFlow(true)

    val isLoading: StateFlow<Boolean> = _isLoading

    // Сообщение об ошибке
    private val _errorMessage = MutableStateFlow<String?>(null)

    val errorMessage: StateFlow<String?> = _errorMessage

    init {
        observeHistory()
    }

    // Получение истории из Room
    private fun observeHistory() {

        viewModelScope.launch {

            try {

                _isLoading.value = true
                _errorMessage.value = null

                getHistoryEntriesUseCase().collect { entries ->

                    _allHistory.value = entries
                    _hasHistory.value = entries.isNotEmpty()
                    _history.value = searchHistoryUseCase(
                        entries,
                        _searchQuery.value
                    )
                    _isLoading.value = false
                }

            } catch (e: CancellationException) {

                throw e

            } catch (e: Exception) {

                _isLoading.value = false

                _errorMessage.value =
                    "Не удалось загрузить историю прослушиваний"
            }
        }
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
        _history.value = searchHistoryUseCase(
            _allHistory.value,
            query
        )
    }

    // Удаление отдельной записи
    fun deleteHistoryEntry(historyId: Long) {

        viewModelScope.launch {

            try {

                _errorMessage.value = null

                deleteHistoryEntryUseCase(historyId)

            } catch (e: CancellationException) {

                throw e

            } catch (e: Exception) {

                _errorMessage.value =
                    "Не удалось удалить запись из истории"
            }
        }
    }

    // Очистка всей истории
    fun clearHistory() {

        viewModelScope.launch {

            try {

                _errorMessage.value = null

                clearHistoryUseCase()

            } catch (e: CancellationException) {

                throw e

            } catch (e: Exception) {

                _errorMessage.value =
                    "Не удалось очистить историю прослушиваний"
            }
        }
    }

    // Закрытие сообщения об ошибке
    fun clearError() {
        _errorMessage.value = null
    }
}