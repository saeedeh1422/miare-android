package ir.miare.androidcodechallenge.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import ir.miare.androidcodechallenge.domain.repository.FollowedPlayerRepo
import ir.miare.androidcodechallenge.domain.repository.LeagueRepo
import ir.miare.androidcodechallenge.domain.usecase.GetFollowedPlayersUseCase
import ir.miare.androidcodechallenge.domain.usecase.LeagueStatsUseCase
import ir.miare.androidcodechallenge.domain.usecase.SortLeagueStatsUseCase
import ir.miare.androidcodechallenge.domain.usecase.ToggleFollowPlayerUseCase

@Module
@InstallIn(ViewModelComponent::class)
object UseCaseModule {
    @Provides
    fun provideLeagueStatsUseCase(
        leagueRepo: LeagueRepo,
        followedPlayerUseCase: GetFollowedPlayersUseCase
    ): LeagueStatsUseCase =
        LeagueStatsUseCase(leagueRepo, followedPlayerUseCase)

    @Provides
    fun provideSortLeagueStatsUseCase():
            SortLeagueStatsUseCase =
        SortLeagueStatsUseCase()

    @Provides
    fun provideFollowedPlayerUseCase(followedPlayerRepo: FollowedPlayerRepo):
            GetFollowedPlayersUseCase =
        GetFollowedPlayersUseCase(followedPlayerRepo)

    @Provides
    fun provideToggleFollowPlayerUseCase(followedPlayerRepo: FollowedPlayerRepo):
            ToggleFollowPlayerUseCase =
        ToggleFollowPlayerUseCase(followedPlayerRepo)

}