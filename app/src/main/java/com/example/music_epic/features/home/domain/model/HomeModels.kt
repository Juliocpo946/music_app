package com.example.music_epic.features.home.domain.model

// Modelo limpio para Album
data class Album(
    val id: String,
    val title: String,
    val coverUrl: String,
    val artistName: String
)

// Modelo limpio para Artista
data class Artist(
    val id: String,
    val name: String,
    val imageUrl: String
)

// Modelo limpio para Canción (Track)
data class Track(
    val id: String,
    val title: String,
    val artistName: String,
    val coverUrl: String // La imagen suele venir del álbum de la canción
)

data class HomeData(
    val userName: String, // NUEVO: Nombre del usuario
    val newReleases: List<Album>,
    val topTracks: List<Track>,
    val topArtists: List<Artist>,
    val genres: List<String>,
    val recommendations: List<Album> // NUEVO: Lista para "Podría gustarte"
)