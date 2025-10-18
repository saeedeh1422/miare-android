package ir.miare.androidcodechallenge.domain.usecase

import ir.miare.androidcodechallenge.domain.repository.FollowedPlayerRepo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetFollowedPlayersUseCase @Inject constructor(
    private val followedPlayerRepo: FollowedPlayerRepo
) {
    suspend operator fun invoke(): Flow<Set<String>> =
        followedPlayerRepo.getFollowedNames()

}
