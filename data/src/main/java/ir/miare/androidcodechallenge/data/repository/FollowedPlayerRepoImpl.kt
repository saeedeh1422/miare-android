package ir.miare.androidcodechallenge.data.repository

import ir.miare.androidcodechallenge.data.local.FollowedPlayersDataStore
import ir.miare.androidcodechallenge.domain.repository.FollowedPlayerRepo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FollowedPlayerRepoImpl @Inject constructor(private val playersDataStore: FollowedPlayersDataStore) :
    FollowedPlayerRepo {
    override suspend fun getFollowedNames(): Flow<Set<String>> =
        playersDataStore.followedNames

    override suspend fun toggleFollow(playerId: String) {
        playersDataStore.toggleFollow(playerId)
    }
}