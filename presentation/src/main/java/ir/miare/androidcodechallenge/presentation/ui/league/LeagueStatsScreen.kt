import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import ir.miare.androidcodechallenge.domain.model.LeagueStats
import ir.miare.androidcodechallenge.domain.model.Player
import ir.miare.androidcodechallenge.domain.usecase.SortType
import ir.miare.androidcodechallenge.presentation.ui.league.LeagueStatsViewModel
import ir.miare.androidcodechallenge.presentation.ui.league.LeagueUiState

@Composable
fun LeagueStatsScreen(viewModel: LeagueStatsViewModel, onNavigateToFollowed: () -> Unit) {
    val leagueState by viewModel.leagueUiState.collectAsState()


    when (val state = leagueState) {
        is LeagueUiState.Loading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        is LeagueUiState.Success -> {
            val data = state.leagueStats
            LeagueStatsContent(
                data = data,
                onSortSelected = viewModel::sortData,
                onToggleFollow = viewModel::onToggleFollow,
                onNavigateToFollowed
            )
        }

        is LeagueUiState.Error -> {
            Text(
                text = "Error: ${state.message}",
                color = Color.Red,
                modifier = Modifier.padding(16.dp)
            )

        }


    }
}

@Composable
fun LeagueStatsContent(
    data: List<LeagueStats>,
    onSortSelected: (SortType) -> Unit,
    onToggleFollow: (String) -> Unit,
    onNavigateToFollowed: () -> Unit
) {
    var selectedSortType by remember { mutableStateOf(SortType.NONE) }

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Sort by: ${selectedSortType.title}", color = Color.Black
            )
            Button(
                onClick = onNavigateToFollowed,
                modifier = Modifier.clip(RoundedCornerShape(18.dp)),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Green
                )
            ) {
                Text("followings")
            }

        }

        SortOptions(selected = selectedSortType, onSelectedChange = {
            selectedSortType = it
            onSortSelected(it)
        })

        Spacer(Modifier.height(8.dp))

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            when (selectedSortType.name) {
                SortType.BY_TEAM_AND_LEAGUE_RANK.name -> {
                    data.forEach { leagueStats ->
                        item {
                            LeagueHeader("${leagueStats.league.name} ${leagueStats.league.rank}")
                        }
                        items(leagueStats.players) { player ->
                            PlayerItem(player, onToggleFollow)
                        }
                    }

                }

                SortType.BY_MOST_GOALS.name -> {
                    val sortedPlayers =
                        data.flatMap { it.players }.sortedByDescending { it.totalGoal }
                    items(sortedPlayers) { player ->
                        PlayerItem(player, onToggleFollow)
                    }

                }

                SortType.BY_AVG_GOAL_PER_MATCH.name -> {
                    items(data) {
                        LeagueHeader(it.league.name)
                    }
                }

                SortType.NONE.name -> {
                    data.forEach { leagueStats ->
                        item { LeagueHeader(leagueStats.league.name) }
                        items(leagueStats.players) { player ->
                            PlayerItem(player, onToggleFollow)
                        }
                    }

                }
            }
        }
    }
}

@Composable
private fun LeagueHeader(name: String) {
    Text(
        text = name,
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Gray)
            .padding(vertical = 8.dp),
        style = MaterialTheme.typography.bodyMedium,
        textAlign = TextAlign.Center
    )
}

@Composable
fun PlayerItem(
    player: Player, onToggleFollow: (String) -> Unit
) {
    Column(modifier = Modifier.padding(vertical = 8.dp), verticalArrangement = Arrangement.Center) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            var isFollowed by remember {
                mutableStateOf(player.isFollowed)
            }
            Text("${player.name}. ${player.team.name}")
            Button(
                onClick = {
                    onToggleFollow(player.name)
                    isFollowed = !isFollowed
                }, colors = ButtonDefaults.buttonColors(
                    containerColor = if (player.isFollowed) Color.Gray else Color.Green
                ), modifier = Modifier
                    .clip(RoundedCornerShape(18.dp))
                    .widthIn(min = 120.dp)
            ) {
                Text(if (isFollowed) "unFollow" else "Follow")
            }
        }
        Text(
            text = "${player.totalGoal}", style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
fun SortOptions(
    selected: SortType, onSelectedChange: (SortType) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = Color.LightGray)
            .padding(vertical = 8.dp)
    ) {
        SortType.values().forEach { sortType ->
            Row(verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSelectedChange(sortType) }
                    .padding(horizontal = 4.dp)) {
                RadioButton(selected = selected == sortType,
                    onClick = { onSelectedChange(sortType) })
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = sortType.title, style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}


