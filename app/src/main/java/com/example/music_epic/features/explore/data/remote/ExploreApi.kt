package com.example.music_epic.features.explore.data.remote

import com.example.music_epic.features.home.data.model.AlbumDto
import com.example.music_epic.features.home.data.model.ArtistDto
import com.example.music_epic.features.home.data.model.DeezerResponse
import com.example.music_epic.features.home.data.model.TrackDto
import retrofit2.http.GET
import retrofit2.http.Query

interface ExploreApi {
    // Buscador específico de canciones
    @GET("search/track")
    suspend fun searchTracks(@Query("q") query: String): DeezerResponse<TrackDto>

    // Buscador específico de artistas
    @GET("search/artist")
    suspend fun searchArtists(@Query("q") query: String): DeezerResponse<ArtistDto>

    // Buscador específico de álbumes
    @GET("search/album")
    suspend fun searchAlbums(@Query("q") query: String): DeezerResponse<AlbumDto>
}