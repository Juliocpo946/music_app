package com.example.music_epic.features.splash.data.remote

import com.example.music_epic.features.splash.data.model.GenreResponse
import retrofit2.http.GET

interface SplashApi {
    @GET("genre")
    suspend fun getGenres(): GenreResponse
}