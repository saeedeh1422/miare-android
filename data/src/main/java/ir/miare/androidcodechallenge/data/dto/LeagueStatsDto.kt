package ir.miare.androidcodechallenge.data.dto

import com.fasterxml.jackson.annotation.JsonProperty
import ir.miare.androidcodechallenge.domain.model.LeagueStats

data class LeagueStatsDto(
    @JsonProperty("league") var leagueDto: LeagueDto,
    @JsonProperty("players") var playersDto: List<PlayerDto>
){
    fun toDomain(): LeagueStats {
        return LeagueStats(
            league = this.leagueDto.toDomain(),
            players = this.playersDto.map { it.toDomain() }
        )
    }
}
