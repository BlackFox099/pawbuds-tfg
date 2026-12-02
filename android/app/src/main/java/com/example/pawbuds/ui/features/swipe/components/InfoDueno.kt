package com.example.pawbuds.ui.features.swipe.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pawbuds.domain.model.Profile
import com.example.pawbuds.ui.components.ImageCarousel

@Composable
fun ColumnScope.InfoDueno(
    profile: Profile,
    distanceKm: Int
) {
    val photosToShow = profile.photos.ifEmpty {
        listOf("Foto 1 de ${profile.name}", "Foto 2 de ${profile.name}")
    }

    ImageCarousel(
        images = photosToShow,
        modifier = Modifier
            .fillMaxWidth()
            .weight(1f)
    )

    Spacer(modifier = Modifier.height(8.dp))

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "${profile.name}, ${profile.age}",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp
        )
        Text(
            text = "A $distanceKm km · ${profile.walkType}",
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Medium,
            fontSize = 13.sp
        )
    }

    if (!profile.bio.isNullOrBlank()) {
        Text(
            text = profile.bio,
            color = Color.Gray,
            fontSize = 14.sp,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}