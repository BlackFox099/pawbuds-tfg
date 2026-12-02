package com.example.pawbuds.ui.features.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pawbuds.domain.model.Profile
import com.example.pawbuds.domain.repositories.ProfileRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val profileRepository: ProfileRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    private var currentProfileId: String = ""

    init {
        cargarPerfil()
    }

    fun cargarPerfil() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            profileRepository.getMyProfile().fold(
                onSuccess = { profile ->
                    currentProfileId = profile.id
                    _uiState.update {
                        it.copy(
                            fotos = profile.photos,
                            nombre = profile.name,
                            edad = if (profile.age > 0) profile.age.toString() else "",
                            tipoPaseo = profile.walkType,
                            horario = profile.preferredSchedule ?: "",
                            chuches = profile.carriesTreats ?: "",
                            estiloPaseo = profile.walkStyle ?: "",
                            descripcion = profile.bio ?: "",
                            dogs = profile.dogs,
                            isLoading = false
                        )
                    }
                },
                onFailure = { e ->
                    _uiState.update {
                        it.copy(isLoading = false, errorMessage = e.message ?: "Error al cargar el perfil")
                    }
                }
            )
        }
    }

    fun onAddPhoto(photoUri: String) {
        _uiState.update { it.copy(fotos = it.fotos + photoUri) }
    }

    fun onNombreChanged(value: String) {
        _uiState.update { it.copy(nombre = value) }
    }

    fun onEdadChanged(value: String) {
        _uiState.update { it.copy(edad = value) }
    }

    fun onTipoPaseoChanged(value: String) {
        _uiState.update { it.copy(tipoPaseo = value) }
    }

    fun onHorarioChanged(value: String) {
        _uiState.update { it.copy(horario = value) }
    }

    fun onChuchesChanged(value: String) {
        _uiState.update { it.copy(chuches = value) }
    }

    fun onEstiloPaseoChanged(value: String) {
        _uiState.update { it.copy(estiloPaseo = value) }
    }

    fun onDescripcionChanged(value: String) {
        _uiState.update { it.copy(descripcion = value) }
    }

    fun saveProfile() {
        val current = _uiState.value
        if (current.nombre.isBlank() || current.edad.isBlank() || current.tipoPaseo.isBlank()) {
            _uiState.update { it.copy(errorMessage = "Rellena todos los campos obligatorios (*)") }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            val profileToSave = Profile(
                id = currentProfileId,
                name = current.nombre,
                age = current.edad.toIntOrNull() ?: 0,
                walkType = current.tipoPaseo,
                preferredSchedule = current.horario.ifBlank { null },
                carriesTreats = current.chuches.ifBlank { null },
                walkStyle = current.estiloPaseo.ifBlank { null },
                bio = current.descripcion.ifBlank { null },
                photos = current.fotos,
                dogs = current.dogs
            )

            profileRepository.updateMyProfile(profileToSave).fold(
                onSuccess = {
                    _uiState.update { it.copy(isLoading = false, isSavedSuccess = true) }
                },
                onFailure = { e ->
                    _uiState.update {
                        it.copy(isLoading = false, errorMessage = e.message ?: "Error al guardar")
                    }
                }
            )
        }
    }

    fun resetSaveState() {
        _uiState.update { it.copy(isSavedSuccess = false) }
    }
}