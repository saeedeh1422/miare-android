package ir.miare.androidcodechallenge.domain.repository

import kotlinx.coroutines.flow.Flow

interface FollowedPlayerRepo {
    suspend fun getFollowedNames(): Flow<Set<String>>
    suspend fun toggleFollow(playerId: String)
}