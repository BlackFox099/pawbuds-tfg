package com.example.pawbuds.data.repository

import com.example.pawbuds.data.local.dao.ChatDao
import com.example.pawbuds.data.local.entity.MatchEntity
import com.example.pawbuds.domain.model.Dog
import com.example.pawbuds.domain.model.Profile
import com.example.pawbuds.domain.model.SwipeCandidate
import com.example.pawbuds.domain.repositories.SwipeRepository
import kotlinx.coroutines.delay
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SwipeRepositoryImpl @Inject constructor(private val chatDao: ChatDao) : SwipeRepository {

    private val mockCandidates = listOf(
        SwipeCandidate(
            distanceKm = 2,
            profile = Profile(
                id = "user_2",
                name = "Laura",
                age = 27,
                walkType = "Parques cercanos",
                preferredSchedule = "Tardes",
                carriesTreats = "Siempre",
                walkStyle = "Tranquilo y charlando",
                bio = "Buscando compis de parque para que Luna socialice con perros tranquilos.",
                dogs = listOf(
                    Dog(
                        id = "dog_201",
                        ownerId = "user_2",
                        name = "Luna",
                        size = "Pequeño (<10kg)",
                        age = 2,
                        energyLevel = "Media (Juguetón)",
                        breed = "Beagle",
                        gender = "Hembra",
                        isNeutered = true
                    )
                )
            )
        ),
        SwipeCandidate(
            distanceKm = 4,
            profile = Profile(
                id = "user_3",
                name = "Carlos",
                age = 31,
                walkType = "Rutas largas / Campo",
                preferredSchedule = "Fines de semana",
                carriesTreats = "A veces",
                walkStyle = "Deportivo / Paso rápido",
                bio = "Salimos todos los sábados al monte. Si tienes un perro con batería infinita, escríbenos.",
                dogs = listOf(
                    Dog(
                        id = "dog_301",
                        ownerId = "user_3",
                        name = "Thor",
                        size = "Grande (>25kg)",
                        age = 4,
                        energyLevel = "Alta (Incansable)",
                        breed = "Pastor Belga",
                        gender = "Macho",
                        isNeutered = true
                    ),
                    Dog(
                        id = "dog_302",
                        ownerId = "user_3",
                        name = "Nala",
                        size = "Mediano (10-25kg)",
                        age = 1,
                        energyLevel = "Alta (Incansable)",
                        breed = "Border Collie",
                        gender = "Hembra",
                        isNeutered = false
                    )
                )
            )
        ),
        SwipeCandidate(
            distanceKm = 1,
            profile = Profile(
                id = "user_4",
                name = "Marta",
                age = 24,
                walkType = "Alrededor de casa",
                preferredSchedule = "Noches",
                carriesTreats = "Siempre",
                walkStyle = "Soltarlos a jugar",
                bio = "Paseos cortos entre semana por el barrio.",
                dogs = listOf(
                    Dog(
                        id = "dog_401",
                        ownerId = "user_4",
                        name = "Coco",
                        size = "Pequeño (<10kg)",
                        age = 5,
                        energyLevel = "Baja (Tranquilo)",
                        breed = "Carlino",
                        gender = "Macho",
                        isNeutered = true
                    )
                )
            )
        )
    )

    override suspend fun getCandidates(): Result<List<SwipeCandidate>> {
        delay(300) // Simula latencia de red
        return Result.success(mockCandidates)
    }

    override suspend fun swipeRight(targetUserId: String): Result<Boolean> {
        delay(150)
        val candidate = mockCandidates.find { it.profile.id == targetUserId }
        val isMatch = targetUserId == "user_2"

        if (isMatch && candidate != null) {
            val dogNames = candidate.profile.dogs.joinToString(", ") { it.name }
            chatDao.upsertMatch(
                MatchEntity(
                    matchId = "match_${candidate.profile.id}",
                    otherUserId = candidate.profile.id,
                    otherUserName = candidate.profile.name,
                    otherUserMainPhoto = candidate.profile.photos.firstOrNull(),
                    dogNames = dogNames,
                    lastMessage = "¡Habéis hecho match! Rompe el hielo 🐾",
                    lastMessageTimestamp = System.currentTimeMillis(),
                    unreadCount = 1
                )
            )
        }
        return Result.success(isMatch)
    }

    override suspend fun swipeLeft(targetUserId: String): Result<Unit> {
        delay(100)
        return Result.success(Unit)
    }
}