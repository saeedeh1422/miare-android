package ir.miare.androidcodechallenge.data.dto

import android.os.Parcelable
import com.fasterxml.jackson.annotation.JsonProperty
import ir.miare.androidcodechallenge.domain.model.Team
import kotlinx.parcelize.Parcelize

@Parcelize
data class TeamDto(
    @JsonProperty("name") val name: String,
    @JsonProperty("rank") val rank: Int
) : Parcelable{
    fun toDomain(): Team {
        return Team(
            name = this.name,
            rank = this.rank
        )
    }
}


