package com.example.pawbuds.ui.features.swipe.components

import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.example.pawbuds.domain.model.SwipeCandidate

@Composable
fun SwipeCard(
    candidate: SwipeCandidate,
    onSwipeLeft: () -> Unit,
    onSwipeRight: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Se reinicia a 0f automáticamente cada vez que entra un nuevo candidato
    var offsetX by remember(candidate.profile.id) { mutableFloatStateOf(0f) }
    val swipeThreshold = 300f

    Card(
        modifier = modifier
            .fillMaxSize()
            .graphicsLayer {
                translationX = offsetX
                rotationZ = (offsetX / 35f).coerceIn(-15f, 15f)
            }
            .pointerInput(candidate.profile.id) {
                detectHorizontalDragGestures(
                    onDragEnd = {
                        when {
                            offsetX > swipeThreshold -> onSwipeRight()
                            offsetX < -swipeThreshold -> onSwipeLeft()
                            else -> offsetX = 0f
                        }
                    },
                    onDragCancel = { offsetX = 0f },
                    onHorizontalDrag = { change, dragAmount ->
                        change.consume()
                        offsetX += dragAmount
                    }
                )
            },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            InfoDueno(
                profile = candidate.profile,
                distanceKm = candidate.distanceKm
            )
            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))
            InfoPerro(dogs = candidate.profile.dogs)
            Spacer(modifier = Modifier.height(12.dp))
            ActionButtonsRow(
                onDislike = onSwipeLeft,
                onLike = onSwipeRight
            )
        }
    }
}