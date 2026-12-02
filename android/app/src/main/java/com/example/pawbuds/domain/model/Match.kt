package com.example.pawbuds.domain.model

data class Match(
    val matchId: String,
    val otherUserId: String,
    val otherUserName: String,
    val otherUserMainPhoto: String?,
    val dogNames: String,
    val lastMessage: String?,
    val lastMessageTimestamp: Long,
    val unreadCount: Int = 0
)