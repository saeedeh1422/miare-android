package ir.miare.androidcodechallenge.data.dto

import com.fasterxml.jackson.annotation.JsonProperty
import ir.miare.androidcodechallenge.domain.model.League


data class LeagueDto(
    @JsonProperty("name") val name: String,
    @JsonProperty("country") val country: String,
    @JsonProperty("rank") val rank: Int,
    @JsonProperty("total_matches") val totalMatches: Int,
){
    fun toDomain(): League {
        return League(
            name = this.name,
            country = this.country,
            rank = this.rank,
            totalMatches = this.totalMatches
        )
    }
}