package com.example.music_epic.features.splash.data.remote

import com.example.music_epic.features.home.data.model.DeezerResponse
import com.example.music_epic.features.splash.data.model.GenreDto
import retrofit2.http.GET

interface SplashApi {
    @GET("genre")
    suspend fun getGenres(): DeezerResponse<GenreDto>
}