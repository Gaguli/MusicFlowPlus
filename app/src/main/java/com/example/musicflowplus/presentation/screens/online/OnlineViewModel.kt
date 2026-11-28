package com.example.musicflowplus.presentation.screens.online

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.musicflowplus.domain.model.Track
import com.example.musicflowplus.domain.usecase.SearchOnlineTracksUseCase
import com.example.musicflowplus.domain.usecase.AddFavoriteTrackUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class OnlineUiState(
    val query: String = "",
    val isLoading: Boolean = false,
    val tracks: List<Track> = emptyList(),
    val errorMessage: String? = null
)

@HiltViewModel
class OnlineViewModel @Inject constructor(
    private val searchOnlineTracksUseCase: SearchOnlineTracksUseCase,
    private val addFavoriteTrackUseCase: AddFavoriteTrackUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(OnlineUiState())
    val uiState: StateFlow<OnlineUiState> = _uiState

    fun onQueryChanged(query: String) { _uiState.value = _uiState.value.copy(query = query) }
    fun addFavorite(track: Track) = viewModelScope.launch { addFavoriteTrackUseCase(track) }

    fun search() {
        val query = _uiState.value.query.trim()
        if (query.isBlank()) return
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            runCatching { searchOnlineTracksUseCase(query) }
                .onSuccess { tracks ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        tracks = tracks,
                        errorMessage = if (tracks.isEmpty()) "Ничего не найдено" else null
                    )
                }
                .onFailure { error ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        tracks = emptyList(),
                        errorMessage = error.message ?: "Не удалось загрузить онлайн-музыку"
                    )
                }
        }
    }
}
