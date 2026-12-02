package com.example.pawbuds.domain.repositories

import com.example.pawbuds.domain.model.SwipeCandidate

interface SwipeRepository {
    suspend fun getCandidates(): Result<List<SwipeCandidate>>
    suspend fun swipeRight(targetUserId: String): Result<Boolean> // true si hay Match mutuo
    suspend fun swipeLeft(targetUserId: String): Result<Unit>
}