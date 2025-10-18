package ir.miare.androidcodechallenge.data.dto

import android.os.Parcelable
import com.fasterxml.jackson.annotation.JsonProperty
import ir.miare.androidcodechallenge.domain.model.Player
import kotlinx.parcelize.Parcelize

@Parcelize
data class PlayerDto(
    @JsonProperty("name") val name: String,
    @JsonProperty("team") val teamDto: TeamDto,
    @JsonProperty("total_goal") val totalGoal: Int
) : Parcelable{
    fun toDomain(): Player {
        return Player(
            name = this.name,
            team = this.teamDto.toDomain(),
            totalGoal = this.totalGoal
        )
    }
}