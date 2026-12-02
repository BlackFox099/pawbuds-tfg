package com.example.pawbuds.ui.features.profile

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.pawbuds.ui.components.FormDropdown
import com.example.pawbuds.ui.features.profile.components.PhotoEditor
import com.example.pawbuds.ui.features.profile.perro.DogViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InfoPerroScreen(
    viewModel: DogViewModel,
    onBackClick: () -> Unit)
    {
    val uiState by viewModel.uiState.collectAsState()

        val photoPickerLauncher = rememberLauncherForActivityResult(
            contract = ActivityResultContracts.PickVisualMedia(),
            onResult = { uri ->
                if(uri != null){
                    viewModel.onAddPhoto(uri.toString())
                }
            }
        )

    LaunchedEffect(uiState.isSavedSuccess) {
        if (uiState.isSavedSuccess) {
            viewModel.resetSaveState()
            onBackClick()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Info Perro") },
                navigationIcon = { IconButton(onClick = onBackClick) { Icon(Icons.Default.ArrowBack, "Volver") } }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            if (uiState.errorMessage != null) {
                Text(text = uiState.errorMessage!!, color = MaterialTheme.colorScheme.error)
                Spacer(modifier = Modifier.height(8.dp))
            }

            Text("Fotos de tu perro", fontWeight = FontWeight.Bold)
            Text("Tus Fotos", fontWeight = FontWeight.Bold)
            PhotoEditor(photos = uiState.fotos
                , onAddPhotoClick = { photoPickerLauncher.launch(
                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                ) })

            HorizontalDivider()

            // OBLIGATORIOS
            OutlinedTextField(
                value = uiState.nombre,
                onValueChange = viewModel::onNombreChanged,
                label = { Text("Nombre *") },
                modifier = Modifier.fillMaxWidth()
            )

            FormDropdown(
                label = "Tamaño *",
                options = listOf("Pequeño (1-10kg)", "Mediano (10-25kg)", "Grande (25-40kg)", "Gigante (+40kg)"),
                selectedOption = uiState.tamano,
                onOptionSelected = viewModel::onTamanoChanged
            )

            OutlinedTextField(
                value = uiState.edad,
                onValueChange = viewModel::onEdadChanged,
                label = { Text("Edad (Años) *") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            FormDropdown(
                label = "Nivel de Energía *",
                options = listOf("Baja (Tranquilo)", "Media (Juguetón)", "Alta (Incansable)"),
                selectedOption = uiState.energia,
                onOptionSelected = viewModel::onEnergiaChanged
            )

            HorizontalDivider()
            Text("Opcionales", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)

            // OPCIONALES
            FormDropdown(
                label = "Raza (Opcional)",
                options = listOf("Mestizo", "Golden Retriever", "Labrador", "Pastor Alemán", "Bulldog", "Caniche", "Otros..."),
                selectedOption = uiState.raza,
                onOptionSelected = viewModel::onRazaChanged
            )

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Box(modifier = Modifier.weight(1f)) {
                    FormDropdown("Género", listOf("Macho", "Hembra"), uiState.genero, viewModel::onGeneroChanged)
                }
                Box(modifier = Modifier.weight(1f)) {
                    FormDropdown("Castrado", listOf("Sí", "No"), uiState.castrado, viewModel::onCastradoChanged)
                }
            }

            OutlinedTextField(
                value = uiState.alergias,
                onValueChange = viewModel::onAlergiasChanged,
                label = { Text("Alergias o cuidados especiales (Opcional)") },
                modifier = Modifier.fillMaxWidth().height(100.dp),
                maxLines = 3
            )

            Button(
                onClick = viewModel::saveDogProfile,
                modifier = Modifier.fillMaxWidth().height(50.dp),
                enabled = !uiState.isLoading
            ) {
                if (uiState.isLoading) {
                    CircularProgressIndicator(modifier = Modifier.size(24.dp), color = MaterialTheme.colorScheme.onPrimary)
                } else {
                    Text("Guardar Perro")
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}