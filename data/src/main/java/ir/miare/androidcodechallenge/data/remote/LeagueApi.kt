package ir.miare.androidcodechallenge.data.remote

import ir.logicbase.mockfit.Mock
import ir.miare.androidcodechallenge.data.dto.LeagueStatsDto
import retrofit2.http.GET

interface LeagueApi {
    @Mock("data.json")
    @GET("list")
    suspend fun getData(): List<LeagueStatsDto>
}