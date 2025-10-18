package ir.miare.androidcodechallenge.presentation.ui.league

import ir.miare.androidcodechallenge.domain.model.LeagueStats

sealed class LeagueUiState {
    object Loading : LeagueUiState()
    data class Success(val leagueStats: List<LeagueStats>) : LeagueUiState()
    data class Error(val message: String) : LeagueUiState()
}