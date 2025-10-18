package ir.miare.androidcodechallenge.presentation.ui.league

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import ir.miare.androidcodechallenge.domain.model.LeagueStats
import ir.miare.androidcodechallenge.domain.model.Player
import ir.miare.androidcodechallenge.domain.usecase.LeagueStatsUseCase
import ir.miare.androidcodechallenge.domain.usecase.SortLeagueStatsUseCase
import ir.miare.androidcodechallenge.domain.usecase.SortType
import ir.miare.androidcodechallenge.domain.usecase.ToggleFollowPlayerUseCase
import ir.miare.androidcodechallenge.domain.util.DataResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LeagueStatsViewModel @Inject constructor(
    private val leagueStatsUseCase: LeagueStatsUseCase,
    private val sortLeagueStatsUseCase: SortLeagueStatsUseCase,
    private val onToggleFollowPlayerUseCase: ToggleFollowPlayerUseCase
) : ViewModel() {

    private val _leagueUiState = MutableStateFlow<LeagueUiState>(LeagueUiState.Loading)
    val leagueUiState: StateFlow<LeagueUiState> = _leagueUiState

    private val _followedPlayer = MutableStateFlow<List<Player>>(emptyList())
    val followedPlayer = _followedPlayer.asStateFlow()

    private var allData: List<LeagueStats> = emptyList()
    private var currentSort: SortType = SortType.NONE


    init {
        fetchLeagueData()
    }

    private fun fetchLeagueData() {
        viewModelScope.launch {
            leagueStatsUseCase().collect { result ->
                when (result) {
                    is DataResult.Success -> {
                        allData = result.value
                        _followedPlayer.value = result.value.flatMap {
                            it.players.filter { player ->
                                player.isFollowed
                            }
                        }
                        applySort(currentSort)
                    }

                    is DataResult.Error -> _leagueUiState.value =
                        LeagueUiState.Error(result.error ?: "Unknown Error!")

                    is DataResult.NetworkError -> _leagueUiState.value =
                        LeagueUiState.Error("network error!")
                }
            }
        }
    }

    fun sortData(sortType: SortType) {
        currentSort = sortType
        applySort(sortType)
    }

    fun onToggleFollow(name: String) = viewModelScope.launch {
        onToggleFollowPlayerUseCase(name)
    }


    private fun applySort(sortType: SortType) {
        _leagueUiState.value = LeagueUiState.Success(sortLeagueStatsUseCase(allData, sortType))
    }

}