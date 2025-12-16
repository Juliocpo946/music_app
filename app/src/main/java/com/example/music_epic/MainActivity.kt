package com.example.music_epic

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.example.music_epic.core.navigation.AppNavGraph
import com.example.music_epic.shared.theme.MusicEpicTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint // ¡CRUCIAL! Sin esto, Hilt no funciona y la app se cierra.
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            // Envolvemos toda la app en tu tema personalizado
            MusicEpicTheme {
                // Creamos el controlador de navegación
                val navController = rememberNavController()

                // Llamamos al "Mapa" de navegación que definimos en core/navigation
                AppNavGraph(navController = navController)
            }
        }
    }
}