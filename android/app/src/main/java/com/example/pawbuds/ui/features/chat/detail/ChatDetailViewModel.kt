package com.example.pawbuds.ui.features.chat.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pawbuds.domain.repositories.ChatRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatDetailViewModel @Inject constructor(
    private val chatRepository: ChatRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val matchId: String = checkNotNull(savedStateHandle["matchId"])

    private val _uiState = MutableStateFlow(ChatDetailUiState())
    val uiState: StateFlow<ChatDetailUiState> = _uiState.asStateFlow()

    init {
        loadMatchAndMessages()
    }

    private fun loadMatchAndMessages() {
        viewModelScope.launch {
            val match = chatRepository.getMatchById(matchId)
            _uiState.update { it.copy(match = match) }
            chatRepository.markMatchAsRead(matchId)
        }

        viewModelScope.launch {
            chatRepository.observeMessages(matchId).collect { messages ->
                _uiState.update { it.copy(messages = messages) }
                chatRepository.markMatchAsRead(matchId)
            }
        }
    }

    fun onInputChanged(newText: String) {
        _uiState.update { it.copy(inputText = newText) }
    }

    fun sendMessage() {
        val textToSend = _uiState.value.inputText.trim()
        if (textToSend.isBlank() || _uiState.value.isSending) return

        _uiState.update { it.copy(inputText = "", isSending = true) }

        viewModelScope.launch {
            chatRepository.sendMessage(matchId, textToSend)
            _uiState.update { it.copy(isSending = false) }
        }
    }
}