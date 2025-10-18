package ir.miare.androidcodechallenge.data.repository

import ir.miare.androidcodechallenge.data.remote.LeagueApi
import ir.miare.androidcodechallenge.data.util.safeApiCall
import ir.miare.androidcodechallenge.domain.model.LeagueStats
import ir.miare.androidcodechallenge.domain.repository.LeagueRepo
import ir.miare.androidcodechallenge.domain.util.DataResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class LeagueRepoImpl @Inject constructor(
    private val service: LeagueApi
) : LeagueRepo {
    override suspend fun getLeagueData(): Flow<DataResult<List<LeagueStats>>> = flow {
        emit(safeApiCall {
            service.getData().map { it.toDomain() }
        })
    }

}