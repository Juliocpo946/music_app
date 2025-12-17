package com.example.music_epic.features.home.data.repository

import android.content.SharedPreferences
import com.example.music_epic.core.util.Resource
import com.example.music_epic.features.home.data.remote.HomeApi
import com.example.music_epic.features.home.domain.model.Album
import com.example.music_epic.features.home.domain.model.Artist
import com.example.music_epic.features.home.domain.model.HomeData
import com.example.music_epic.features.home.domain.model.Track
import com.example.music_epic.features.home.domain.repository.HomeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class HomeRepositoryImpl @Inject constructor(
    private val api: HomeApi,
    private val prefs: SharedPreferences // Inyectamos prefs para leer datos del usuario
) : HomeRepository {

    override fun getHomeData(): Flow<Resource<HomeData>> = flow {
        emit(Resource.Loading())
        try {
            // 1. Obtener datos del usuario guardados
            val nickname = prefs.getString("user_nickname", "Usuario") ?: "Usuario"
            val genreIdsString = prefs.getString("user_genres", "") ?: ""

            // Convertimos "123,456" a una lista de Strings
            val genreIds = if (genreIdsString.isNotEmpty()) {
                genreIdsString.split(",")
            } else {
                emptyList()
            }

            // 2. Llamadas básicas a la API
            val newReleases = api.getNewReleases().data.map { it.toDomain() }
            val topTracks = api.getTopTracks().data.map { it.toDomain() }
            val topArtists = api.getTopArtists().data.map { it.toDomain() }
            val genres = api.getGenres().data.map { it.name }

            // 3. Lógica para "Podría gustarte"
            var recommendations: List<Album> = emptyList()

            if (genreIds.isNotEmpty()) {
                // Elegimos un género al azar de los favoritos del usuario para variar cada vez que entra
                val randomGenreId = genreIds.random()
                try {
                    val genreReleases = api.getGenreReleases(randomGenreId)
                    recommendations = genreReleases.data.map { it.toDomain() }
                } catch (e: Exception) {
                    // Si falla la recomendación, no rompemos todo el Home, solo dejamos la lista vacía
                    e.printStackTrace()
                }
            }

            emit(Resource.Success(
                HomeData(
                    userName = nickname, // Pasamos el nombre real
                    newReleases = newReleases,
                    topTracks = topTracks,
                    topArtists = topArtists,
                    genres = genres,
                    recommendations = recommendations // Pasamos las recomendaciones
                )
            ))
        } catch (e: Exception) {
            emit(Resource.Error("Error al cargar datos: ${e.localizedMessage}"))
        }
    }
}