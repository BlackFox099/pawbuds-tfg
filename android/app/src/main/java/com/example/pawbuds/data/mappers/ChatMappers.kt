package com.example.pawbuds.data.mapper

import com.example.pawbuds.data.local.entity.MatchEntity
import com.example.pawbuds.data.local.entity.MessageEntity
import com.example.pawbuds.domain.model.Match
import com.example.pawbuds.domain.model.Message

fun MatchEntity.toDomain(): Match = Match(
    matchId = matchId,
    otherUserId = otherUserId,
    otherUserName = otherUserName,
    otherUserMainPhoto = otherUserMainPhoto,
    dogNames = dogNames,
    lastMessage = lastMessage,
    lastMessageTimestamp = lastMessageTimestamp,
    unreadCount = unreadCount
)

fun Match.toEntity(): MatchEntity = MatchEntity(
    matchId = matchId,
    otherUserId = otherUserId,
    otherUserName = otherUserName,
    otherUserMainPhoto = otherUserMainPhoto,
    dogNames = dogNames,
    lastMessage = lastMessage,
    lastMessageTimestamp = lastMessageTimestamp,
    unreadCount = unreadCount
)

fun MessageEntity.toDomain(): Message = Message(
    id = id,
    matchId = matchId,
    senderId = senderId,
    content = content,
    timestamp = timestamp,
    isSentByMe = isSentByMe,
    status = status
)

fun Message.toEntity(): MessageEntity = MessageEntity(
    id = id,
    matchId = matchId,
    senderId = senderId,
    content = content,
    timestamp = timestamp,
    isSentByMe = isSentByMe,
    status = status
)