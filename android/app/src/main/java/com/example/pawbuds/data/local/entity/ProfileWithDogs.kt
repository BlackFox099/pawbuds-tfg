package com.example.pawbuds.data.local.entity

import androidx.room.Embedded
import androidx.room.Relation

data class ProfileWithDogs(
    @Embedded val profile: ProfileEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "ownerId"
    )
    val dogs: List<DogEntity>
)