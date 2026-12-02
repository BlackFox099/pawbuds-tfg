package com.example.pawbuds.ui.features.swipe

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pawbuds.domain.repositories.SwipeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SwipeViewModel @Inject constructor(
    private val swipeRepository: SwipeRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SwipeUiState())
    val uiState: StateFlow<SwipeUiState> = _uiState.asStateFlow()

    init {
        loadCandidates()
    }

    fun loadCandidates() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            swipeRepository.getCandidates().fold(
                onSuccess = { list ->
                    _uiState.update { it.copy(candidates = list, isLoading = false) }
                },
                onFailure = { e ->
                    _uiState.update {
                        it.copy(isLoading = false, errorMessage = e.message ?: "Error al cargar perfiles")
                    }
                }
            )
        }
    }

    fun onSwipeRight() {
        val currentCandidate = _uiState.value.candidates.firstOrNull() ?: return
        removeTopCandidate()

        viewModelScope.launch {
            swipeRepository.swipeRight(currentCandidate.profile.id).onSuccess { isMatch ->
                if (isMatch) {
                    _uiState.update { it.copy(matchedCandidate = currentCandidate) }
                }
            }
        }
    }

    fun onSwipeLeft() {
        val currentCandidate = _uiState.value.candidates.firstOrNull() ?: return
        removeTopCandidate()

        viewModelScope.launch {
            swipeRepository.swipeLeft(currentCandidate.profile.id)
        }
    }

    private fun removeTopCandidate() {
        _uiState.update { state ->
            state.copy(candidates = state.candidates.drop(1))
        }
    }

    fun dismissMatchDialog() {
        _uiState.update { it.copy(matchedCandidate = null) }
    }
}