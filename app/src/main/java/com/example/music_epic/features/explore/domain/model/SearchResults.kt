package com.example.music_epic.features.explore.domain.model

import com.example.music_epic.features.home.domain.model.Album
import com.example.music_epic.features.home.domain.model.Artist
import com.example.music_epic.features.home.domain.model.Track

data class SearchResults(
    val tracks: List<Track> = emptyList(),
    val artists: List<Artist> = emptyList(),
    val albums: List<Album> = emptyList()
) {
    // Helper para saber si no encontramos nada
    fun isEmpty() = tracks.isEmpty() && artists.isEmpty() && albums.isEmpty()
}