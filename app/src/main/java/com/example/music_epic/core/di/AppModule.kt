package com.example.music_epic.core.di

import android.app.Application
import android.content.Context
import android.content.SharedPreferences
import com.example.music_epic.core.network.ApiClient
import com.example.music_epic.core.util.Constants
import com.example.music_epic.features.explore.data.remote.ExploreApi
import com.example.music_epic.features.explore.data.repository.ExploreRepositoryImpl
import com.example.music_epic.features.explore.domain.repository.ExploreRepository
import com.example.music_epic.features.home.data.remote.HomeApi
import com.example.music_epic.features.home.data.repository.HomeRepositoryImpl
import com.example.music_epic.features.home.domain.repository.HomeRepository
import com.example.music_epic.features.splash.data.remote.SplashApi
import com.example.music_epic.features.splash.data.repository.SplashRepositoryImpl
import com.example.music_epic.features.splash.domain.repository.SplashRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    // 1. ApiClient (Centraliza Retrofit)
    @Provides
    @Singleton
    fun provideApiClient(): ApiClient {
        return ApiClient()
    }

    // 2. SharedPreferences (Para guardar/leer datos locales)
    @Provides
    @Singleton
    fun provideSharedPreferences(app: Application): SharedPreferences {
        // Asegúrate de que Constants.PREFERENCES_NAME esté definido en Constants.kt
        // o usa "music_epic_prefs" directamente si prefieres.
        return app.getSharedPreferences(Constants.PREFERENCES_NAME, Context.MODE_PRIVATE)
    }

    // --- FEATURE: SPLASH / ONBOARDING ---

    @Provides
    @Singleton
    fun provideSplashApi(apiClient: ApiClient): SplashApi {
        return apiClient.createService(SplashApi::class.java)
    }

    @Provides
    @Singleton
    fun provideSplashRepository(
        api: SplashApi,
        prefs: SharedPreferences
    ): SplashRepository {
        return SplashRepositoryImpl(api, prefs)
    }

    // --- FEATURE: HOME ---

    @Provides
    @Singleton
    fun provideHomeApi(apiClient: ApiClient): HomeApi {
        return apiClient.createService(HomeApi::class.java)
    }

    @Provides
    @Singleton
    fun provideHomeRepository(
        api: HomeApi,
        prefs: SharedPreferences // Inyectamos prefs para leer el usuario/géneros
    ): HomeRepository {
        return HomeRepositoryImpl(api, prefs)
    }

    // --- FEATURE: EXPLORE ---

    @Provides
    @Singleton
    fun provideExploreApi(apiClient: ApiClient): ExploreApi {
        return apiClient.createService(ExploreApi::class.java)
    }

    @Provides
    @Singleton
    fun provideExploreRepository(
        api: ExploreApi,
        splashApi: SplashApi // Reusamos SplashApi para obtener las categorías (géneros)
    ): ExploreRepository {
        return ExploreRepositoryImpl(api, splashApi)
    }
}