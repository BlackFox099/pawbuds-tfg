package com.example.pawbuds.ui.features.profile.perro

data class DogUiState(
    val fotos: List<String> = emptyList(),
    val nombre: String = "",
    val tamano: String = "",
    val edad: String = "",
    val energia: String = "",
    val raza: String = "",
    val genero: String = "",
    val castrado: String = "",
    val alergias: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isSavedSuccess: Boolean = false
)