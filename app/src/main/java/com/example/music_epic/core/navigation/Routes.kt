package com.example.music_epic.core.navigation

sealed class Route(val route: String) {
    object Splash : Route("splash_screen")      // Solo logo + decisión
    object Onboarding : Route("onboarding_screen") // Formulario (Nombre/Géneros)
    object Home : Route("home_screen")          // Pantalla principal
}