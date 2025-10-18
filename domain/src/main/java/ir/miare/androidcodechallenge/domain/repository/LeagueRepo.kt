package ir.miare.androidcodechallenge.domain.repository

import ir.miare.androidcodechallenge.domain.model.LeagueStats
import ir.miare.androidcodechallenge.domain.util.DataResult
import kotlinx.coroutines.flow.Flow

interface LeagueRepo {
    suspend fun getLeagueData(): Flow<DataResult<List<LeagueStats>>>
}
