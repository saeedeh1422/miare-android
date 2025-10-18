package ir.miare.androidcodechallenge.presentation.ui.followedplayer

import PlayerItem
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ir.miare.androidcodechallenge.domain.model.Player
import ir.miare.androidcodechallenge.presentation.ui.league.LeagueStatsViewModel

@Composable
fun FollowedPlayerScreen(viewModel: LeagueStatsViewModel) {
    val players by viewModel.followedPlayer.collectAsState()
    FollowedPlayerContent(players, viewModel::onToggleFollow)
}

@Composable
fun FollowedPlayerContent(
    players: List<Player>,
    onToggleFollow: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(modifier.padding(16.dp)) {
        items(players) { player ->
            PlayerItem(player, onToggleFollow)
        }
    }
}

