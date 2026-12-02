package com.example.pawbuds.ui.features.profile.perro

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pawbuds.domain.model.Dog
import com.example.pawbuds.domain.repositories.ProfileRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DogViewModel @Inject constructor(
    private val profileRepository: ProfileRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val dogId: String? = savedStateHandle["dogId"]
    val isEditMode: Boolean = dogId != null

    private val _uiState = MutableStateFlow(DogUiState())
    val uiState: StateFlow<DogUiState> = _uiState.asStateFlow()

    init {
        if (dogId != null) {
            cargarPerro(dogId)
        }
    }

    private fun cargarPerro(id: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            profileRepository.getMyProfile().fold(
                onSuccess = { user ->
                    val dog = user.dogs.find {it.id == id}
                    if (dog != null) {
                        _uiState.update {
                            it.copy(
                                fotos = dog.photos,
                                nombre = dog.name,
                                tamano = dog.size,
                                edad = dog.age.toString(),
                                energia = dog.energyLevel,
                                raza = dog.breed ?: "",
                                genero = dog.gender ?: "",
                                castrado = when (dog.isNeutered) {
                                    true -> "Sí"
                                    false -> "No"
                                    null -> ""
                                },
                                alergias = dog.allergies ?: "",
                                isLoading = false
                            )
                        }
                    } else {
                        _uiState.update { it.copy(isLoading = false) }
                    }
                },
                onFailure = {
                    _uiState.update { it.copy(isLoading = false, errorMessage = "Error al cargar perro") }
                }
            )
        }
    }

    fun onAddPhoto(uri: String) { _uiState.update { it.copy(fotos = it.fotos + uri) } }
    fun onNombreChanged(v: String) { _uiState.update { it.copy(nombre = v) } }
    fun onTamanoChanged(v: String) { _uiState.update { it.copy(tamano = v) } }
    fun onEdadChanged(v: String) { _uiState.update { it.copy(edad = v) } }
    fun onEnergiaChanged(v: String) { _uiState.update { it.copy(energia = v) } }
    fun onRazaChanged(v: String) { _uiState.update { it.copy(raza = v) } }
    fun onGeneroChanged(v: String) { _uiState.update { it.copy(genero = v) } }
    fun onCastradoChanged(v: String) { _uiState.update { it.copy(castrado = v) } }
    fun onAlergiasChanged(v: String) { _uiState.update { it.copy(alergias = v) } }

    fun saveDogProfile() {
        val current = _uiState.value
        if (current.nombre.isBlank() || current.tamano.isBlank() || current.edad.isBlank() || current.energia.isBlank()) {
            _uiState.update { it.copy(errorMessage = "Rellena todos los campos obligatorios (*)") }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            val dogToSave = Dog(
                id = dogId ?: java.util.UUID.randomUUID().toString(),
                ownerId = "1",
                name = current.nombre,
                size = current.tamano,
                age = current.edad.toIntOrNull() ?: 0,
                energyLevel = current.energia,
                breed = current.raza.ifBlank { null },
                gender = current.genero.ifBlank { null },
                isNeutered = when (current.castrado) {
                    "Sí" -> true
                    "No" -> false
                    else -> null
                },
                allergies = current.alergias.ifBlank { null },
                photos = current.fotos
            )

            val result = if (isEditMode){
                profileRepository.updateDog(dogToSave)
            } else {
                profileRepository.addDog(dogToSave)
            }

            result.fold(
                onSuccess = { _uiState.update { it.copy(isLoading = false, isSavedSuccess = true) } },
                onFailure = { e -> _uiState.update { it.copy(isLoading = false, errorMessage = e.message) } }
            )
        }
    }

    fun resetSaveState() { _uiState.update { it.copy(isSavedSuccess = false) } }
}