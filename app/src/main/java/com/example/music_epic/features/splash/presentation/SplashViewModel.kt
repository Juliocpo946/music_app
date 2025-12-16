package com.example.music_epic.features.splash.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.music_epic.core.util.Resource
import com.example.music_epic.features.splash.data.model.GenreDto
import com.example.music_epic.features.splash.domain.repository.SplashRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val repository: SplashRepository
) : ViewModel() {

    // Estado de la UI
    private val _uiState = MutableStateFlow(SplashState())
    val uiState = _uiState.asStateFlow()

    init {
        checkUserSession()
        fetchGenres()
    }

    private fun checkUserSession() {
        viewModelScope.launch {
            if (repository.isUserRegistered()) {
                _uiState.value = _uiState.value.copy(isUserRegistered = true)
            }
        }
    }

    fun fetchGenres() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)

            val result = repository.getDeezerGenres()

            when(result) {
                is Resource.Success -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        genres = result.data ?: emptyList()
                    )
                }
                is Resource.Error -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = "Sin conexión a internet. Puedes explorar tus archivos locales."
                    )
                }
                else -> Unit
            }
        }
    }

    fun onNicknameChanged(text: String) {
        _uiState.value = _uiState.value.copy(nickname = text)
    }

    fun toggleGenreSelection(genreId: Long) {
        val currentSelection = _uiState.value.selectedGenreIds.toMutableList()
        if (currentSelection.contains(genreId)) {
            currentSelection.remove(genreId)
        } else {
            currentSelection.add(genreId)
        }
        _uiState.value = _uiState.value.copy(selectedGenreIds = currentSelection)
    }

    fun saveAndContinue(onSuccess: () -> Unit) {
        viewModelScope.launch {
            val state = _uiState.value
            if (state.nickname.isNotBlank()) {
                repository.saveUserPreferences(state.nickname, state.selectedGenreIds)
                onSuccess()
            }
        }
    }
}

// Data Class para el estado (Mantiene la UI limpia)
data class SplashState(
    val isLoading: Boolean = true,
    val genres: List<GenreDto> = emptyList(),
    val error: String? = null,
    val nickname: String = "",
    val selectedGenreIds: List<Long> = emptyList(),
    val isUserRegistered: Boolean = false
)