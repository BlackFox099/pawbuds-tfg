package com.example.pawbuds.domain.model

data class Message(
    val id: String,
    val matchId: String,
    val senderId: String,
    val content: String,
    val timestamp: Long,
    val isSentByMe: Boolean,
    val status: String = "SENT"
)