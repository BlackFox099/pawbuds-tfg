package com.example.pawbuds.domain.model

data class Profile(
    val id: String,
    val name: String,
    val age: Int,
    val walkType: String,
    val preferredSchedule: String? = null,
    val carriesTreats: String? = null,
    val walkStyle: String? = null,
    val bio: String? = null,
    val photos: List<String> = emptyList(),
    val dogs: List<Dog> = emptyList()
)