package com.ivanpoyda.filmoteca.model

/**
 * Modelo de datos inmutable que representa una película del catálogo.
 */
data class Pellicula(
    val id: String,
    val title: String,
    val originalTitle: String = "",
    val director: String = "",
    val releaseDate: String = "",
    val runningTime: String = "",
    val rtScore: String = "",
    val description: String = "",
    val image: String = "",
    val movieBanner: String? = null,
    val esPreferida: Boolean = false
)