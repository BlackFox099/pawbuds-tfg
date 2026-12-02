package com.example.pawbuds.ui.features.profile

import MyDogsSection
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.pawbuds.ui.components.BottomNavigation
import com.example.pawbuds.ui.components.FormDropdown
import com.example.pawbuds.ui.features.profile.components.PhotoEditor

// Importa aquí tu PhotoEditor desde el paquete donde lo tengas guardado

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    navController: NavController,
    viewModel: ProfileViewModel = hiltViewModel(),
    onNavigateToInfoPerro: (String?) -> Unit,
    onNavigateToSwipe: () -> Unit,
    onNavigateToChatList: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    // Recarga el perfil y los perros al volver desde InfoPerroScreen
    LaunchedEffect(Unit) {
        viewModel.cargarPerfil()
    }

    // Muestra confirmación al guardar
    LaunchedEffect(uiState.isSavedSuccess) {
        if (uiState.isSavedSuccess) {
            snackbarHostState.showSnackbar("Perfil guardado correctamente")
            viewModel.resetSaveState()
        }
    }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
        onResult = { uri ->
            if (uri != null) viewModel.onAddPhoto(uri.toString())
        }
    )

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Mi Perfil") })
        },bottomBar = {
            BottomNavigation(
                currentScreen = "profile",
                onNavigateToProfile = {},
                onNavigateToSwipe = onNavigateToSwipe,
                onNavigateToChatList = onNavigateToChatList
                ) // Usa la misma llamada que en Chats/Swipe
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(modifier = Modifier.height(4.dp))

            if (uiState.errorMessage != null) {
                Text(
                    text = uiState.errorMessage!!,
                    color = MaterialTheme.colorScheme.error
                )
            }

            // --- BLOQUE DUEÑO ---
            Text("Tus Fotos", fontWeight = FontWeight.Bold)
            PhotoEditor(
                photos = uiState.fotos,
                onAddPhotoClick = {
                    photoPickerLauncher.launch(
                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                    )
                }
            )

            HorizontalDivider()

            OutlinedTextField(
                value = uiState.nombre,
                onValueChange = viewModel::onNombreChanged,
                label = { Text("Tu Nombre *") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = uiState.edad,
                onValueChange = viewModel::onEdadChanged,
                label = { Text("Tu Edad *") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            FormDropdown(
                label = "Tipo de paseo habitual *",
                options = listOf("Alrededor de casa", "Parques cercanos", "Rutas largas / Campo", "Pipican"),
                selectedOption = uiState.tipoPaseo,
                onOptionSelected = viewModel::onTipoPaseoChanged
            )

            HorizontalDivider()
            Text(
                text = "Detalles opcionales",
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            FormDropdown(
                label = "Horario preferido",
                options = listOf("Mañanas", "Mediodía", "Tardes", "Noches", "Fines de semana"),
                selectedOption = uiState.horario,
                onOptionSelected = viewModel::onHorarioChanged
            )

            FormDropdown(
                label = "¿Sueles llevar chuches?",
                options = listOf("Siempre", "A veces", "Nunca (consultar antes)"),
                selectedOption = uiState.chuches,
                onOptionSelected = viewModel::onChuchesChanged
            )

            FormDropdown(
                label = "Estilo de paseo",
                options = listOf("Tranquilo y charlando", "Deportivo / Paso rápido", "Soltarlos a jugar"),
                selectedOption = uiState.estiloPaseo,
                onOptionSelected = viewModel::onEstiloPaseoChanged
            )

            OutlinedTextField(
                value = uiState.descripcion,
                onValueChange = viewModel::onDescripcionChanged,
                label = { Text("Información adicional (Opcional)") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp),
                maxLines = 4
            )

            Button(
                onClick = viewModel::saveProfile,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                enabled = !uiState.isLoading
            ) {
                if (uiState.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                } else {
                    Text("Guardar Perfil")
                }
            }

            HorizontalDivider()

            // --- BLOQUE PERROS ---
            MyDogsSection(
                dogs = uiState.dogs,
                onDogClick = { dogId -> onNavigateToInfoPerro(dogId) },
                onAddDogClick = { onNavigateToInfoPerro(null) }
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}