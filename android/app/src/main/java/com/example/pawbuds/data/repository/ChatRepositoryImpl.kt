package com.example.pawbuds.data.repository

import com.example.pawbuds.data.local.dao.ChatDao
import com.example.pawbuds.data.local.entity.MatchEntity
import com.example.pawbuds.data.local.entity.MessageEntity
import com.example.pawbuds.data.mapper.toDomain
import com.example.pawbuds.domain.model.Match
import com.example.pawbuds.domain.model.Message
import com.example.pawbuds.domain.repositories.ChatRepository
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ChatRepositoryImpl @Inject constructor(
    private val chatDao: ChatDao
) : ChatRepository {

    private val simulationScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private var hasSeeded = false

    override fun observeMatches(): Flow<List<Match>> {
        return chatDao.observeMatches()
            .onStart { ensureInitialData() }
            .map { entities -> entities.map { it.toDomain() } }
    }

    override suspend fun getMatchById(matchId: String): Match? {
        return chatDao.getMatchById(matchId)?.toDomain()
    }

    override fun observeMessages(matchId: String): Flow<List<Message>> {
        return chatDao.observeMessagesForMatch(matchId)
            .map { entities -> entities.map { it.toDomain() } }
    }

    override suspend fun sendMessage(matchId: String, content: String): Result<Unit> {
        return try {
            val now = System.currentTimeMillis()
            val myMessage = MessageEntity(
                id = UUID.randomUUID().toString(),
                matchId = matchId,
                senderId = "me",
                content = content.trim(),
                timestamp = now,
                isSentByMe = true,
                status = "SENT"
            )
            chatDao.insertMessage(myMessage)
            chatDao.updateLastMessage(
                matchId = matchId,
                lastMessage = myMessage.content,
                timestamp = now,
                unreadIncrement = 0
            )

            // Simulación de respuesta en tiempo real desde el otro usuario
            simulationScope.launch {
                delay(2000)
                val replyTime = System.currentTimeMillis()
                val match = chatDao.getMatchById(matchId) ?: return@launch
                val replyText = "¡Genial! A ${match.dogNames} le viene perfecto, nos vemos por el parque 🐾"
                val replyEntity = MessageEntity(
                    id = UUID.randomUUID().toString(),
                    matchId = matchId,
                    senderId = match.otherUserId,
                    content = replyText,
                    timestamp = replyTime,
                    isSentByMe = false,
                    status = "SENT"
                )
                chatDao.insertMessage(replyEntity)
                chatDao.updateLastMessage(
                    matchId = matchId,
                    lastMessage = replyText,
                    timestamp = replyTime,
                    unreadIncrement = 0
                )
            }

            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun markMatchAsRead(matchId: String) {
        chatDao.markMatchAsRead(matchId)
    }

    private suspend fun ensureInitialData() {
        if (hasSeeded) return
        hasSeeded = true
        if (chatDao.getMatchesCount() == 0) {
            val initialTime = System.currentTimeMillis() - 3_600_000L // Hace 1 hora
            val demoMatch = MatchEntity(
                matchId = "match_demo_1",
                otherUserId = "user_demo",
                otherUserName = "Sofía",
                otherUserMainPhoto = null,
                dogNames = "Max",
                lastMessage = "¡Hola! ¿Sueles bajar al parque central por las tardes?",
                lastMessageTimestamp = initialTime,
                unreadCount = 1
            )
            val demoMessage = MessageEntity(
                id = UUID.randomUUID().toString(),
                matchId = "match_demo_1",
                senderId = "user_demo",
                content = "¡Hola! ¿Sueles bajar al parque central por las tardes?",
                timestamp = initialTime,
                isSentByMe = false,
                status = "SENT"
            )
            chatDao.upsertMatch(demoMatch)
            chatDao.insertMessage(demoMessage)
        }
    }
}