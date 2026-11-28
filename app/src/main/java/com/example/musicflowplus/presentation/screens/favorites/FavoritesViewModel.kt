package com.example.musicflowplus.presentation.screens.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.musicflowplus.domain.model.Track
import com.example.musicflowplus.domain.usecase.AddFavoriteTrackUseCase
import com.example.musicflowplus.domain.usecase.DeleteFavoriteTrackUseCase
import com.example.musicflowplus.domain.usecase.GetFavoriteTracksUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val getFavoriteTracksUseCase: GetFavoriteTracksUseCase,
    private val addFavoriteTrackUseCase: AddFavoriteTrackUseCase,
    private val deleteFavoriteTrackUseCase: DeleteFavoriteTrackUseCase
) : ViewModel() {
    private val _favoriteTracks = MutableStateFlow<List<Track>>(emptyList())
    val favoriteTracks: StateFlow<List<Track>> = _favoriteTracks

    init {
        viewModelScope.launch { getFavoriteTracksUseCase().collect { _favoriteTracks.value = it } }
    }

    fun addTrack(track: Track) = viewModelScope.launch { addFavoriteTrackUseCase(track) }
    fun deleteTrack(track: Track) = viewModelScope.launch { deleteFavoriteTrackUseCase(track) }
}
