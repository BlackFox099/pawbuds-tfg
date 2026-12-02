package com.example.pawbuds.ui.features.chat.detail

import com.example.pawbuds.domain.model.Match
import com.example.pawbuds.domain.model.Message

data class ChatDetailUiState(
    val match: Match? = null,
    val messages: List<Message> = emptyList(),
    val inputText: String = "",
    val isSending: Boolean = false
)