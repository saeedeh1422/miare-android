package ir.miare.androidcodechallenge.domain.usecase

import ir.miare.androidcodechallenge.domain.model.LeagueStats
import ir.miare.androidcodechallenge.domain.repository.LeagueRepo
import ir.miare.androidcodechallenge.domain.util.DataResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class LeagueStatsUseCase @Inject constructor(
    private val leagueRepo: LeagueRepo,
    private val followedPlayersUseCase: GetFollowedPlayersUseCase
) {
    operator fun invoke(): Flow<DataResult<List<LeagueStats>>> = flow {
        combine(
            leagueRepo.getLeagueData(),
            followedPlayersUseCase(),

            ) { result, names ->
            when (result) {
                is DataResult.Success -> {
                    val updateLeague = result.value.map { leagueStats ->
                        leagueStats.copy(
                            players = leagueStats.players.map { player ->
                                player.copy(
                                    isFollowed = names.contains(player.name)
                                )
                            }
                        )

                    }
                    DataResult.Success(updateLeague)
                }

                is DataResult.Error -> DataResult.Error(result.code, result.error)
                is DataResult.NetworkError -> DataResult.NetworkError

            }

        }.collect {
            emit(it)
        }

    }
}