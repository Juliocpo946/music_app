package com.example.music_epic.features.splash.domain.repository

import com.example.music_epic.core.util.Resource
import com.example.music_epic.features.splash.data.model.GenreDto
import kotlinx.coroutines.flow.Flow

interface SplashRepository {
    suspend fun isUserRegistered(): Boolean

    // ESTA FUNCIÓN FALTABA EN LA INTERFAZ:
    suspend fun saveUserPreferences(nickname: String, genreIds: List<String>)

    fun getGenres(): Flow<Resource<List<GenreDto>>>
}