package com.example.music_epic.core.navigation

sealed class Route(val route: String) {
    // Features principales (Bottom Bar)
    object Home : Route("home")
    object Explore : Route("explore")
    object Library : Route("library")
    object Profile : Route("profile")

    // Pantallas sueltas
    object Splash : Route("splash")
    object Player : Route("player")

    // Rutas con argumentos
    object SongDetail : Route("song_detail/{songId}") {
        fun createRoute(songId: String) = "song_detail/$songId"
    }

    object AlbumDetail : Route("album_detail/{albumId}") {
        fun createRoute(albumId: String) = "album_detail/$albumId"
    }
}