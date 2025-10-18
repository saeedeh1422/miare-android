package ir.miare.androidcodechallenge.app

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import dagger.hilt.android.AndroidEntryPoint
import ir.miare.androidcodechallenge.presentation.ui.league.LeagueStatsViewModel

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private val viewModel: LeagueStatsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppNavigation(viewModel)
        }
    }
}


