package com.example.music_epic.core.network

import com.example.music_epic.core.util.Constants
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ApiClient @Inject constructor() {

    // Instancia de Retrofit configurada
    val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(Constants.DEEZER_BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            // Aquí podrías agregar OkHttpClient con Interceptores si necesitaras logs
            .build()
    }

    // Método helper para crear servicios (Opcional, pero útil)
    fun <T> createService(serviceClass: Class<T>): T {
        return retrofit.create(serviceClass)
    }
}