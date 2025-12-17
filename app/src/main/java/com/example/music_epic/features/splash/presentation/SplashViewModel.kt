package com.example.music_epic.features.splash.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.music_epic.features.splash.domain.repository.SplashRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

// Definimos los destinos posibles desde el Splash
enum class SplashDestination { Home, Onboarding }

data class SplashUiState(
    val destination: SplashDestination? = null
)

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val repository: SplashRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SplashUiState())
    val uiState = _uiState.asStateFlow()

    init {
        checkUserSession()
    }

    private fun checkUserSession() {
        viewModelScope.launch {
            // Verifica si el usuario ya completó el registro anteriormente
            val isUserRegistered = repository.isUserRegistered()

            // Decide el destino
            _uiState.value = SplashUiState(
                destination = if (isUserRegistered) SplashDestination.Home else SplashDestination.Onboarding
            )
        }
    }
}