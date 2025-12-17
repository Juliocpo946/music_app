package com.example.music_epic.shared.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.music_epic.core.navigation.Route
import com.example.music_epic.features.explore.presentation.ExploreScreen
import com.example.music_epic.features.home.presentation.HomeScreen

@Composable
fun MainScreen() {
    val navController = rememberNavController()

    // Definimos las pantallas del Bottom Bar
    val items = listOf(
        Route.Home,
        Route.Explore
    )

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.primary
            ) {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                items.forEach { screen ->
                    val isSelected = currentDestination?.hierarchy?.any { it.route == screen.route } == true

                    NavigationBarItem(
                        icon = {
                            // Iconos según la ruta
                            val icon = if (screen == Route.Home) Icons.Default.Home else Icons.Default.Search
                            Icon(icon, contentDescription = null)
                        },
                        label = { Text(if (screen == Route.Home) "Inicio" else "Explorar") },
                        selected = isSelected,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.onSecondaryContainer,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            indicatorColor = MaterialTheme.colorScheme.secondaryContainer
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        // NavHost ANIDADO para las pestañas
        NavHost(
            navController = navController,
            startDestination = Route.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Route.Home.route) {
                HomeScreen(
                    onNavigateToAlbum = { /* TODO */ },
                    onNavigateToPlayer = { /* TODO */ }
                )
            }
            composable(Route.Explore.route) {
                ExploreScreen(
                    onNavigateToPlayer = { /* TODO */ }
                )
            }
        }
    }
}