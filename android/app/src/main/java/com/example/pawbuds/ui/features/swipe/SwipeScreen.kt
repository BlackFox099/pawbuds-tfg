package com.example.pawbuds.ui.features.swipe

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.pawbuds.ui.components.BottomNavigation
import com.example.pawbuds.ui.components.TopBar
import com.example.pawbuds.ui.features.swipe.components.SwipeCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SwipeScreen(
    viewModel: SwipeViewModel = hiltViewModel(),
    onNavigateToChatList: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToNotification: () -> Unit = {},
    onNavigateToSettings: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()
    val currentCandidate = uiState.candidates.firstOrNull()

    // Diálogo emergente cuando hay Match mutuo
    uiState.matchedCandidate?.let { matched ->
        AlertDialog(
            onDismissRequest = viewModel::dismissMatchDialog,
            title = { Text("¡Es un Match! 🐾", fontWeight = FontWeight.Bold) },
            text = {
                Text("A ${matched.profile.name} también le gustaría pasear contigo. ¿Quieres abrir el chat ahora?")
            },
            confirmButton = {
                Button(onClick = {
                    viewModel.dismissMatchDialog()
                    onNavigateToChatList()
                }) {
                    Text("Ir a Chats")
                }
            },
            dismissButton = {
                TextButton(onClick = viewModel::dismissMatchDialog) {
                    Text("Seguir viendo")
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopBar(
                onNavigateToNotification = onNavigateToNotification,
                onNavigateToSettings = onNavigateToSettings
            )
        },
        bottomBar = {
            BottomNavigation(
                currentScreen = "swipe",
                onNavigateToSwipe = {},
                onNavigateToChatList = onNavigateToChatList,
                onNavigateToProfile = onNavigateToProfile
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            when {
                uiState.isLoading -> {
                    CircularProgressIndicator()
                }
                currentCandidate != null -> {
                    SwipeCard(
                        candidate = currentCandidate,
                        onSwipeLeft = viewModel::onSwipeLeft,
                        onSwipeRight = viewModel::onSwipeRight
                    )
                }
                else -> {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "No hay más perfiles cerca por ahora",
                            style = MaterialTheme.typography.titleMedium,
                            textAlign = TextAlign.Center
                        )
                        Button(onClick = viewModel::loadCandidates) {
                            Text("Volver a buscar")
                        }
                    }
                }
            }
        }
    }
}