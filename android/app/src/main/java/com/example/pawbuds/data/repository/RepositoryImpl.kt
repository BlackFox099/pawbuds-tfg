package com.example.pawbuds.data.repository

import com.example.pawbuds.data.local.dao.ProfileDao
import com.example.pawbuds.data.mapper.toDomain
import com.example.pawbuds.data.mapper.toEntity
import com.example.pawbuds.domain.model.Dog
import com.example.pawbuds.domain.model.Profile
import com.example.pawbuds.domain.repositories.ProfileRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProfileRepositoryImpl @Inject constructor(
    private val profileDao: ProfileDao
) : ProfileRepository {

    override suspend fun getMyProfile(): Result<Profile> {
        return try {
            val existing = profileDao.getMyProfile()
            if (existing != null) {
                Result.success(existing.toDomain())
            } else {
                // Semilla inicial la primera vez que se abre la app sin datos locales
                val initialProfile = Profile(
                    id = "1",
                    name = "Alberto",
                    age = 25,
                    walkType = "Alrededor de casa",
                    dogs = listOf(
                        Dog(
                            id = "dog_1",
                            ownerId = "1",
                            name = "Toby",
                            size = "Mediano (10-25kg)",
                            age = 3,
                            energyLevel = "Media (Juguetón)",
                            breed = "Mestizo",
                            gender = "Macho",
                            isNeutered = true
                        )
                    )
                )
                profileDao.upsertProfile(initialProfile.toEntity())
                profileDao.upsertDogs(initialProfile.dogs.map { it.toEntity() })
                Result.success(initialProfile)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateMyProfile(profile: Profile): Result<Profile> {
        return try {
            val safeId = profile.id.ifBlank { "1" }
            val updated = profile.copy(id = safeId)
            profileDao.upsertProfile(updated.toEntity())
            Result.success(updated)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun addDog(dog: Dog): Result<Dog> {
        return try {
            val currentOwnerId = profileDao.getMyProfile()?.profile?.id ?: "1"
            val dogToSave = dog.copy(ownerId = currentOwnerId)
            profileDao.upsertDog(dogToSave.toEntity())
            Result.success(dogToSave)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateDog(dog: Dog): Result<Dog> {
        return try {
            profileDao.upsertDog(dog.toEntity())
            Result.success(dog)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteDog(dogId: String): Result<Unit> {
        return try {
            profileDao.deleteDogById(dogId)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}