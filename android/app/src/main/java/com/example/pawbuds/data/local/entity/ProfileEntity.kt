package com.example.pawbuds.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "profiles")
data class ProfileEntity(
    @PrimaryKey val id: String,
    val name: String,
    val age: Int,
    val walkType: String,
    val preferredSchedule: String?,
    val carriesTreats: String?,
    val walkStyle: String?,
    val bio: String?,
    val photos: List<String>
)