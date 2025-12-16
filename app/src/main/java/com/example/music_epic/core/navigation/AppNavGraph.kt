package com.example.music_epic.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.music_epic.features.home.presentation.HomeScreen
import com.example.music_epic.features.splash.presentation.SplashScreen

@Composable
fun AppNavGraph(
    navController: NavHostController,
    startDestination: String = Route.Splash.route // Inicia en Splash
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        // Pantalla Splash
        composable(Route.Splash.route) {
            SplashScreen(navController = navController)
        }

        // Pantalla Home
        composable(Route.Home.route) {
            HomeScreen(navController = navController)
        }

        // ... Agrega aquí Explore, Library, etc. cuando las tengas
    }
}