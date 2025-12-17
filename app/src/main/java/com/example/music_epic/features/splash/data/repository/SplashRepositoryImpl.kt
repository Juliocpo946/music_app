package com.example.music_epic.features.splash.data.repository

import android.content.SharedPreferences
import com.example.music_epic.core.util.Resource
import com.example.music_epic.features.splash.data.model.GenreDto
import com.example.music_epic.features.splash.data.remote.SplashApi
import com.example.music_epic.features.splash.domain.repository.SplashRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class SplashRepositoryImpl @Inject constructor(
    private val api: SplashApi,
    private val prefs: SharedPreferences
) : SplashRepository {

    override suspend fun isUserRegistered(): Boolean {
        return prefs.getBoolean("is_registered", false)
    }

    // AQUÍ ESTÁ LA LÓGICA DE GUARDADO QUE FALTABA CONECTAR
    override suspend fun saveUserPreferences(nickname: String, genreIds: List<String>) {
        prefs.edit().apply {
            putString("user_nickname", nickname)
            // Guardamos "123,456"
            putString("user_genres", genreIds.joinToString(","))
            putBoolean("is_registered", true)
            apply()
        }
    }

    override fun getGenres(): Flow<Resource<List<GenreDto>>> = flow {
        emit(Resource.Loading())
        try {
            val response = api.getGenres()
            emit(Resource.Success(response.data))
        } catch (e: Exception) {
            emit(Resource.Error("Error: ${e.localizedMessage}"))
        }
    }
}