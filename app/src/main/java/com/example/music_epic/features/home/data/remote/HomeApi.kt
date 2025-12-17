package com.example.music_epic.features.home.data.remote

import com.example.music_epic.features.home.data.model.AlbumDto
import com.example.music_epic.features.home.data.model.ArtistDto
import com.example.music_epic.features.home.data.model.DeezerResponse
import com.example.music_epic.features.home.data.model.GenreDto
import com.example.music_epic.features.home.data.model.TrackDto
import retrofit2.http.GET
import retrofit2.http.Path

interface HomeApi {
    @GET("editorial/0/releases")
    suspend fun getNewReleases(): DeezerResponse<AlbumDto>

    @GET("chart/0/tracks")
    suspend fun getTopTracks(): DeezerResponse<TrackDto>

    @GET("chart/0/artists")
    suspend fun getTopArtists(): DeezerResponse<ArtistDto>

    @GET("genre")
    suspend fun getGenres(): DeezerResponse<GenreDto>

    // NUEVO: Obtener lanzamientos por ID de género (para "Podría gustarte")
    @GET("editorial/{genre_id}/releases")
    suspend fun getGenreReleases(@Path("genre_id") genreId: String): DeezerResponse<AlbumDto>
}