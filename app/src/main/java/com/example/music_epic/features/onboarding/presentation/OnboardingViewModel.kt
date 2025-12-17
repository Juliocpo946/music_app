package com.example.music_epic.features.onboarding.presentation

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

data class OnboardingUiState(
    val isLoading: Boolean = false,
    val nickname: String = "",
    val genres: List<GenreDto> = emptyList(),
    val selectedGenreIds: Set<String> = emptySet(),
    val isFormValid: Boolean = false,
    val isCompleted: Boolean = false
)

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val repository: SplashRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(OnboardingUiState())
    val uiState = _uiState.asStateFlow()

    init {
        fetchGenres()
    }

    private fun fetchGenres() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            repository.getGenres().collect { result ->
                if (result is Resource.Success) {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        genres = result.data ?: emptyList()
                    )
                } else if (result is Resource.Error) {
                    _uiState.value = _uiState.value.copy(isLoading = false)
                }
            }
        }
    }

    fun onNicknameChanged(text: String) {
        _uiState.value = _uiState.value.copy(nickname = text)
        validateForm()
    }

    fun toggleGenreSelection(genreId: String) {
        val currentSet = _uiState.value.selectedGenreIds.toMutableSet()
        if (currentSet.contains(genreId)) {
            currentSet.remove(genreId)
        } else {
            currentSet.add(genreId)
        }
        _uiState.value = _uiState.value.copy(selectedGenreIds = currentSet)
        validateForm()
    }

    private fun validateForm() {
        val isValid = _uiState.value.nickname.isNotBlank() &&
                _uiState.value.selectedGenreIds.isNotEmpty()
        _uiState.value = _uiState.value.copy(isFormValid = isValid)
    }

    // AQUÍ ESTABA EL ERROR: AHORA SÍ GUARDAMOS
    fun completeOnboarding() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            try {
                // 1. Guardamos en BD (SharedPreferences)
                repository.saveUserPreferences(
                    nickname = _uiState.value.nickname,
                    genreIds = _uiState.value.selectedGenreIds.toList()
                )

                // 2. Notificamos éxito para navegar
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    isCompleted = true
                )
            } catch (e: Exception) {
                // Manejo de error si falla el guardado
                _uiState.value = _uiState.value.copy(isLoading = false)
            }
        }
    }
}