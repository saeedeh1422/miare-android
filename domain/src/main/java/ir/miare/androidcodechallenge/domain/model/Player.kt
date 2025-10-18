package ir.miare.androidcodechallenge.domain.model

data class Player(
    val name: String,
    val team: Team,
    val totalGoal: Int,
    val isFollowed : Boolean = false
)