package com.example.pawbuds.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "matches")
data class MatchEntity(
    @PrimaryKey val matchId: String,
    val otherUserId: String,
    val otherUserName: String,
    val otherUserMainPhoto: String?,
    val dogNames: String, // Ej: "Toby, Luna" para mostrar en la lista de chats
    val lastMessage: String?,
    val lastMessageTimestamp: Long,
    val unreadCount: Int = 0
)