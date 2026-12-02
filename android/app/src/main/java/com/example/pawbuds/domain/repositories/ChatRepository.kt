package com.example.pawbuds.domain.repositories

import com.example.pawbuds.domain.model.Match
import com.example.pawbuds.domain.model.Message
import kotlinx.coroutines.flow.Flow

interface ChatRepository {
    fun observeMatches(): Flow<List<Match>>
    suspend fun getMatchById(matchId: String): Match?
    fun observeMessages(matchId: String): Flow<List<Message>>
    suspend fun sendMessage(matchId: String, content: String): Result<Unit>
    suspend fun markMatchAsRead(matchId: String)
}