package com.example.pawbuds.ui.features.swipe

import com.example.pawbuds.domain.model.SwipeCandidate

data class SwipeUiState(
    val candidates: List<SwipeCandidate> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val matchedCandidate: SwipeCandidate? = null // Si no es null, muestra el diálogo de "¡Es un Match!"
)