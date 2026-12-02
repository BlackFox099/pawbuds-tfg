package com.example.pawbuds.data.local.dao

import androidx.room.*
import com.example.pawbuds.data.local.entity.MatchEntity
import com.example.pawbuds.data.local.entity.MessageEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ChatDao {

    @Query("SELECT * FROM matches ORDER BY lastMessageTimestamp DESC")
    fun observeMatches(): Flow<List<MatchEntity>>

    @Query("SELECT * FROM matches WHERE matchId = :matchId LIMIT 1")
    suspend fun getMatchById(matchId: String): MatchEntity?

    @Query("SELECT COUNT(*) FROM matches")
    suspend fun getMatchesCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertMatch(match: MatchEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertMatches(matches: List<MatchEntity>)

    @Query("UPDATE matches SET lastMessage = :lastMessage, lastMessageTimestamp = :timestamp, unreadCount = unreadCount + :unreadIncrement WHERE matchId = :matchId")
    suspend fun updateLastMessage(
        matchId: String,
        lastMessage: String,
        timestamp: Long,
        unreadIncrement: Int
    )

    @Query("UPDATE matches SET unreadCount = 0 WHERE matchId = :matchId")
    suspend fun markMatchAsRead(matchId: String)

    @Query("SELECT * FROM messages WHERE matchId = :matchId ORDER BY timestamp ASC")
    fun observeMessagesForMatch(matchId: String): Flow<List<MessageEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMessage(message: MessageEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMessages(messages: List<MessageEntity>)

    @Query("DELETE FROM matches")
    suspend fun clearAll()
}