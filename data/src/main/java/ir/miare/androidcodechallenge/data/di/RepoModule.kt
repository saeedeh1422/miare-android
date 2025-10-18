package ir.miare.androidcodechallenge.data.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import ir.miare.androidcodechallenge.data.local.FollowedPlayersDataStore
import ir.miare.androidcodechallenge.data.remote.LeagueApi
import ir.miare.androidcodechallenge.data.repository.FollowedPlayerRepoImpl
import ir.miare.androidcodechallenge.data.repository.LeagueRepoImpl
import ir.miare.androidcodechallenge.domain.repository.FollowedPlayerRepo
import ir.miare.androidcodechallenge.domain.repository.LeagueRepo
import javax.inject.Singleton

@Module
@InstallIn(ViewModelComponent::class)
object RepositoryModule {
    @Provides
    fun provideLeagueRepository(service: LeagueApi): LeagueRepo =
        LeagueRepoImpl(service)

    @Provides
    fun provideFollowedPlayerRepository(dataStore: FollowedPlayersDataStore): FollowedPlayerRepo =
        FollowedPlayerRepoImpl(dataStore)
}