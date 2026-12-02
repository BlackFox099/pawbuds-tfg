package com.example.pawbuds.data.local.dao

import androidx.room.*
import com.example.pawbuds.data.local.entity.DogEntity
import com.example.pawbuds.data.local.entity.ProfileEntity
import com.example.pawbuds.data.local.entity.ProfileWithDogs
import kotlinx.coroutines.flow.Flow

@Dao
interface ProfileDao {

    @Transaction
    @Query("SELECT * FROM profiles LIMIT 1")
    fun observeMyProfile(): Flow<ProfileWithDogs?>

    @Transaction
    @Query("SELECT * FROM profiles LIMIT 1")
    suspend fun getMyProfile(): ProfileWithDogs?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProfile(profile: ProfileEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertDogs(dogs: List<DogEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertDog(dog: DogEntity)

    @Query("DELETE FROM dogs WHERE id = :dogId")
    suspend fun deleteDogById(dogId: String)

    @Query("DELETE FROM profiles")
    suspend fun clearAll() // Útil al hacer Logout
}