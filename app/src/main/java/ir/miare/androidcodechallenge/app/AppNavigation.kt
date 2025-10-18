package ir.miare.androidcodechallenge.app

import LeagueStatsScreen
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import ir.miare.androidcodechallenge.NavConst
import ir.miare.androidcodechallenge.presentation.ui.followedplayer.FollowedPlayerScreen
import ir.miare.androidcodechallenge.presentation.ui.league.LeagueStatsViewModel

@Composable
fun AppNavigation(leagueStatsViewModel: LeagueStatsViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = NavConst.LEAGUE_STATS) {
        composable(NavConst.LEAGUE_STATS) {
            LeagueStatsScreen(
                viewModel = leagueStatsViewModel,
                onNavigateToFollowed = {
                    navController.navigate(NavConst.FOLLOWED_PLAYER)
                }
            )
        }
        composable(NavConst.FOLLOWED_PLAYER) {
            FollowedPlayerScreen(viewModel = leagueStatsViewModel)
        }
    }
}
