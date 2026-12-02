package com.example.pawbuds.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "dogs",
    foreignKeys = [
        ForeignKey(
            entity = ProfileEntity::class,
            parentColumns = ["id"],
            childColumns = ["ownerId"],
            onDelete = ForeignKey.CASCADE // Si se borra el perfil al cerrar sesión, se borran sus perros
        )
    ],
    indices = [Index("ownerId")]
)
data class DogEntity(
    @PrimaryKey val id: String,
    val ownerId: String,
    val name: String,
    val size: String,
    val age: Int,
    val energyLevel: String,
    val breed: String?,
    val gender: String?,
    val isNeutered: Boolean?,
    val allergies: String?,
    val photos: List<String>
)