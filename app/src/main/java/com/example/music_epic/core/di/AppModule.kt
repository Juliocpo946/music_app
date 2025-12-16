package com.example.music_epic.core.di

import android.app.Application
import android.content.Context
import android.content.SharedPreferences
import com.example.music_epic.core.util.Constants
import com.example.music_epic.features.splash.data.remote.SplashApi
import com.example.music_epic.features.splash.domain.repository.SplashRepository
import com.example.music_epic.features.splash.data.repository.SplashRepositoryImpl // Asegúrate de crear este archivo
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(Constants.DEEZER_BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideSplashApi(retrofit: Retrofit): SplashApi {
        return retrofit.create(SplashApi::class.java)
    }

    @Provides
    @Singleton
    fun provideSharedPreferences(app: Application): SharedPreferences {
        return app.getSharedPreferences(Constants.PREFERENCES_NAME, Context.MODE_PRIVATE)
    }

    // Aquí inyectamos la implementación real del repositorio
    @Provides
    @Singleton
    fun provideSplashRepository(
        api: SplashApi,
        prefs: SharedPreferences
    ): SplashRepository {
        return SplashRepositoryImpl(api, prefs)
    }
}