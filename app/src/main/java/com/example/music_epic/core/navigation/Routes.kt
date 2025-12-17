package com.example.music_epic.core.navigation

sealed class Route(val route: String) {
    object Splash : Route("splash_screen")
    object Onboarding : Route("onboarding_screen")
    object Main : Route("main_screen") // Nueva ruta contenedora

    // Rutas internas del Bottom Bar
    object Home : Route("home_inner")
    object Explore : Route("explore_inner")
}