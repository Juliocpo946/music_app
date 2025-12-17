package com.example.music_epic.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.music_epic.features.onboarding.presentation.OnboardingScreen
import com.example.music_epic.features.splash.presentation.SplashScreen
import com.example.music_epic.shared.components.MainScreen

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Route.Splash.route
    ) {
        // 1. SPLASH
        composable(Route.Splash.route) {
            SplashScreen(
                onNavigateToHome = {
                    // Ahora vamos a 'Main', que contiene el Bottom Bar
                    navController.navigate(Route.Main.route) {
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

        // 2. ONBOARDING
        composable(Route.Onboarding.route) {
            OnboardingScreen(
                onOnboardingFinished = {
                    navController.navigate(Route.Main.route) {
                        popUpTo(Route.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }

        // 3. MAIN (Contiene Home y Explore con BottomBar)
        composable(Route.Main.route) {
            MainScreen()
        }
    }
}