package com.example.pawbuds.ui.features.profile

import com.example.pawbuds.domain.model.Dog

data class ProfileUiState(
    // Datos del perfil
    val fotos: List<String> = emptyList(),
    val nombre: String = "",
    val edad: String = "",
    val tipoPaseo: String = "",
    val horario: String = "",
    val chuches: String = "",
    val estiloPaseo: String = "",
    val descripcion: String = "",
    // Lista de perros para el carrusel
    val dogs: List<Dog> = emptyList(),
    // Estados de interfaz
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isSavedSuccess: Boolean = false
)