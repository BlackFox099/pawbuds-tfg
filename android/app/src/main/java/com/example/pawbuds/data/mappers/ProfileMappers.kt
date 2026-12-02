package com.example.pawbuds.data.mapper

import com.example.pawbuds.data.local.entity.DogEntity
import com.example.pawbuds.data.local.entity.ProfileEntity
import com.example.pawbuds.data.local.entity.ProfileWithDogs
import com.example.pawbuds.domain.model.Dog
import com.example.pawbuds.domain.model.Profile

fun DogEntity.toDomain(): Dog = Dog(
    id = id,
    ownerId = ownerId,
    name = name,
    size = size,
    age = age,
    energyLevel = energyLevel,
    breed = breed,
    gender = gender,
    isNeutered = isNeutered,
    allergies = allergies,
    photos = photos
)

fun Dog.toEntity(): DogEntity = DogEntity(
    id = id,
    ownerId = ownerId,
    name = name,
    size = size,
    age = age,
    energyLevel = energyLevel,
    breed = breed,
    gender = gender,
    isNeutered = isNeutered,
    allergies = allergies,
    photos = photos
)

fun ProfileWithDogs.toDomain(): Profile = Profile(
    id = profile.id,
    name = profile.name,
    age = profile.age,
    walkType = profile.walkType,
    preferredSchedule = profile.preferredSchedule,
    carriesTreats = profile.carriesTreats,
    walkStyle = profile.walkStyle,
    bio = profile.bio,
    photos = profile.photos,
    dogs = dogs.map { it.toDomain() }
)

fun Profile.toEntity(): ProfileEntity = ProfileEntity(
    id = id,
    name = name,
    age = age,
    walkType = walkType,
    preferredSchedule = preferredSchedule,
    carriesTreats = carriesTreats,
    walkStyle = walkStyle,
    bio = bio,
    photos = photos
)