package com.example.pawbuds.ui.features.chat.list

import com.example.pawbuds.domain.model.Match

data class ChatListUiState(
    val matches: List<Match> = emptyList(),
    val isLoading: Boolean = true
)