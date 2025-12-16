package com.example.music_epic.shared.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

@Composable
fun MusicEpicTheme(
    // Por defecto usa el tema del sistema, pero permite forzarlo
    darkTheme: Boolean = isSystemInDarkTheme(),
    // ¡AQUÍ ESTÁ LA CLAVE! Recibe el color que quieras usar
    currentThemeColor: AppThemeColor = AppThemeColor.PURPLE,
    content: @Composable () -> Unit
) {
    // 1. Configuración Modo Oscuro (El que más usarás en una app de música)
    val DarkColorScheme = darkColorScheme(
        primary = currentThemeColor.primary,       // El Neón elegido
        onPrimary = EpicBlack,                     // Texto sobre el neón
        secondary = currentThemeColor.secondary,
        background = EpicBlack,                    // Fondo total
        surface = EpicDarkGrey,                    // Fondo de tarjetas
        onBackground = EpicWhite,
        onSurface = EpicWhite,
        error = EpicError
    )

    // 2. Configuración Modo Claro (Por si acaso, aunque apps de música suelen ser dark)
    val LightColorScheme = lightColorScheme(
        primary = currentThemeColor.primary,
        onPrimary = EpicWhite,
        secondary = currentThemeColor.secondary,
        background = EpicWhite,
        surface = EpicWhite, // O un gris muy claro
        onBackground = EpicBlack,
        onSurface = EpicBlack,
        error = EpicError
    )

    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    // 3. Controlar la Barra de Estado (La parte de arriba donde está la hora)
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            // Pintamos la barra del color de fondo (o del primario si quisieras)
            window.statusBarColor = colorScheme.background.toArgb()
            // Controlamos si los iconos son blancos o negros
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    // 4. Inyectar el tema a toda la app
    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        content = content
    )
}