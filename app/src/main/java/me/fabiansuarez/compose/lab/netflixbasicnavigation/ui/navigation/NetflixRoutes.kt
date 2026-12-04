package me.fabiansuarez.compose.lab.netflixbasicnavigation.ui.navigation

import kotlinx.serialization.Serializable

/**
 * Rutas type-safe (Navigation Compose 2.8+).
 * Cada destino es un tipo: el compilador detecta rutas mal escritas
 * y los argumentos viajan como propiedades (data class), no como texto.
 */
@Serializable object Login
@Serializable object RegisterStep1
@Serializable object RegisterStep2
@Serializable object RegisterStep3
@Serializable object Home
