package com.example.pawbuds.domain.model

data class Dog(
    val id: String,
    val ownerId: String,
    val name: String,
    val size: String,
    val age: Int,
    val energyLevel: String,
    val breed: String? = null,
    val gender: String? = null,
    val isNeutered: Boolean? = null,
    val allergies: String? = null,
    val photos: List<String> = emptyList()
)