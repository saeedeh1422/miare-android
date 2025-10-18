package ir.miare.androidcodechallenge.domain.usecase

import ir.miare.androidcodechallenge.domain.repository.FollowedPlayerRepo
import javax.inject.Inject

class ToggleFollowPlayerUseCase @Inject constructor(private val followedPlayerRepo: FollowedPlayerRepo) {
    suspend operator fun invoke(playerName: String) {
        followedPlayerRepo.toggleFollow(playerName)
    }
}