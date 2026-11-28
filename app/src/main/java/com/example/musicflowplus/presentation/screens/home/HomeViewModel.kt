package com.example.musicflowplus.presentation.screens.home

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.musicflowplus.data.local.MediaStoreTrackReader
import com.example.musicflowplus.domain.model.Track
import com.example.musicflowplus.domain.usecase.AddFavoriteTrackUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class HomeUiState(
    val searchQuery: String = "",
    val tracks: List<Track> = emptyList(),
    val isLoading: Boolean = false,
    val message: String? = null
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val mediaStoreTrackReader: MediaStoreTrackReader,
    private val addFavoriteTrackUseCase: AddFavoriteTrackUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState

    fun onSearchChanged(query: String) { _uiState.value = _uiState.value.copy(searchQuery = query) }
    fun addFavorite(track: Track) = viewModelScope.launch { addFavoriteTrackUseCase(track) }

    fun loadLocalTracks(context: Context) {
        if (_uiState.value.isLoading) return
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, message = null)
            runCatching { mediaStoreTrackReader.getLocalTracks(context) }
                .onSuccess { tracks ->
                    _uiState.value = _uiState.value.copy(
                        tracks = tracks,
                        isLoading = false,
                        message = if (tracks.isEmpty()) "Локальные треки не найдены" else null
                    )
                }
                .onFailure {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        message = "Не удалось получить музыку. Проверьте разрешение на аудио."
                    )
                }
        }
    }
}
