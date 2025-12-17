package com.example.music_epic.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.music_epic.features.home.presentation.HomeScreen
import com.example.music_epic.features.onboarding.presentation.OnboardingScreen
import com.example.music_epic.features.splash.presentation.SplashScreen

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Route.Splash.route
    ) {
        // 1. SPLASH: Solo decide a dónde ir
        composable(Route.Splash.route) {
            SplashScreen(
                onNavigateToHome = {
                    navController.navigate(Route.Home.route) {
                        popUpTo(Route.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToOnboarding = {
                    navController.navigate(Route.Onboarding.route) {
                        popUpTo(Route.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        // 2. ONBOARDING: Formulario de entrada
        composable(Route.Onboarding.route) {
            OnboardingScreen(
                onOnboardingFinished = {
                    navController.navigate(Route.Home.route) {
                        popUpTo(Route.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }

        // 3. HOME: Contenido Principal
        composable(Route.Home.route) {
            HomeScreen(
                onNavigateToAlbum = { /* TODO: Navegar a detalle */ },
                onNavigateToPlayer = { /* TODO: Navegar a player */ }
            )
        }
    }
}