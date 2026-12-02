package com.example.pawbuds.domain.repositories

import com.example.pawbuds.domain.model.Dog
import com.example.pawbuds.domain.model.Profile

interface ProfileRepository {
    // Perfil propio
    suspend fun getMyProfile(): Result<Profile>
    suspend fun updateMyProfile(profile: Profile): Result<Profile>

    // Perros propios
    suspend fun addDog(dog: Dog): Result<Dog>
    suspend fun updateDog(dog: Dog): Result<Dog>
    suspend fun deleteDog(dogId: String): Result<Unit>
}