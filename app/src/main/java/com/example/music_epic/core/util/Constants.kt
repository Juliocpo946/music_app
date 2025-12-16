package com.example.music_epic.core.util

object Constants {
    // URL Base Oficial de Deezer
    const val DEEZER_BASE_URL = "https://api.deezer.com/"

    // Tiempos de espera para que la app no se quede "pensando" eternamente
    const val CONNECT_TIMEOUT = 15L // Segundos
    const val READ_TIMEOUT = 15L

    // Constantes de Base de Datos Local
    const val DATABASE_NAME = "music_epic_db"
    const val PREFERENCES_NAME = "music_epic_prefs"
}