package com.example.music_epic.features.home.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.music_epic.core.util.Resource
import com.example.music_epic.features.home.domain.model.Album
import com.example.music_epic.features.home.domain.model.Artist
import com.example.music_epic.features.home.domain.model.Track
import com.example.music_epic.features.home.domain.repository.HomeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: HomeRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadHomeData()
    }

    private fun loadHomeData() {
        viewModelScope.launch {
            repository.getHomeData().collect { result ->
                when(result) {
                    is Resource.Loading -> {
                        _uiState.value = _uiState.value.copy(isLoading = true)
                    }
                    is Resource.Success -> {
                        val data = result.data
                        if (data != null) {
                            _uiState.value = _uiState.value.copy(
                                isLoading = false,
                                userName = data.userName,
                                newReleases = data.newReleases,
                                topTracks = data.topTracks,
                                topArtists = data.topArtists,
                                genres = data.genres,
                                recommendations = data.recommendations
                            )
                        }
                    }
                    is Resource.Error -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            errorMessage = result.message
                        )
                    }
                }
            }
        }
    }
}

data class HomeUiState(
    val isLoading: Boolean = false,
    val userName: String = "",
    val newReleases: List<Album> = emptyList(),
    val topTracks: List<Track> = emptyList(),
    val topArtists: List<Artist> = emptyList(),
    val genres: List<String> = emptyList(),
    val recommendations: List<Album> = emptyList(), // NUEVO
    val errorMessage: String? = null
)