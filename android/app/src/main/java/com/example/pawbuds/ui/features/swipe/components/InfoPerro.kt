package com.example.pawbuds.ui.features.swipe.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pawbuds.domain.model.Dog
import com.example.pawbuds.ui.components.ImageCarousel

@Composable
fun ColumnScope.InfoPerro(dogs: List<Dog>) {
    if (dogs.isEmpty()) return

    // Reinicia el índice a 0 automáticamente cada vez que cambia el candidato
    var perroActualIndex by remember(dogs) { mutableIntStateOf(0) }
    val perroActual = dogs[perroActualIndex]

    val photosToShow = perroActual.photos.ifEmpty {
        listOf("Foto 1 de ${perroActual.name}", "Foto 2 de ${perroActual.name}")
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "${perroActual.name}, ${perroActual.age} años",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
            val detalles = listOfNotNull(
                perroActual.breed,
                perroActual.size.substringBefore(" "),
                perroActual.energyLevel.substringBefore(" ")
            ).joinToString(" · ")

            Text(
                text = detalles,
                color = Color.Gray,
                fontSize = 13.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        if (dogs.size > 1) {
            OutlinedButton(
                onClick = { perroActualIndex = (perroActualIndex + 1) % dogs.size },
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Text("Perro ${perroActualIndex + 1}/${dogs.size}", fontSize = 12.sp)
            }
        }
    }

    Spacer(modifier = Modifier.height(8.dp))

    ImageCarousel(
        images = photosToShow,
        modifier = Modifier
            .fillMaxWidth()
            .weight(1f)
    )
}