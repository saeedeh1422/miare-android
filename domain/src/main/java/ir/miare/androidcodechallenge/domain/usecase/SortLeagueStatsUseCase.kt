package ir.miare.androidcodechallenge.domain.usecase

import ir.miare.androidcodechallenge.domain.model.LeagueStats
import kotlin.collections.sortedBy
import kotlin.collections.sortedByDescending

class SortLeagueStatsUseCase {
    operator fun invoke(
        data: List<LeagueStats>,
        sortType: SortType
    ): List<LeagueStats> {
        return when (sortType) {
            SortType.BY_TEAM_AND_LEAGUE_RANK -> {
                val sortedLeagues = data.sortedByDescending { it.league.rank }
                sortedLeagues.map { leagueStats ->
                    leagueStats.copy(
                        players = leagueStats.players.sortedByDescending { it.team.rank }
                    )
                }
            }

            SortType.BY_MOST_GOALS ->{
                data.sortedByDescending { it.players.maxOfOrNull { p -> p.totalGoal } ?: 0 }
            }

            SortType.BY_AVG_GOAL_PER_MATCH ->
                data.sortedByDescending {
                    val totalGoals = it.players.sumOf { p -> p.totalGoal }
                    if (it.league.totalMatches == 0) 0.0 else totalGoals.toDouble() / it.league.totalMatches
                }

            SortType.NONE -> data
        }
    }
}

enum class SortType(val title: String) {
    BY_TEAM_AND_LEAGUE_RANK("Team Rank & League Rank"),
    BY_MOST_GOALS("Most Goals"),
    BY_AVG_GOAL_PER_MATCH("Average Goals / Match"),
    NONE("None")
}
