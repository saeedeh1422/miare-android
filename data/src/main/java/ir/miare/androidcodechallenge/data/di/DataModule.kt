package ir.miare.androidcodechallenge.data.di

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import ir.miare.androidcodechallenge.data.local.FollowedPlayersDataStore
import ir.miare.androidcodechallenge.data.remote.LeagueApi
import ir.miare.androidcodechallenge.data.remote.buildRetrofit
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    @Provides
    @Singleton
    fun provideRetrofit(@ApplicationContext context: Context): Retrofit =
        buildRetrofit(context)

    @Provides
    @Singleton
    fun provideLeagueApi(retrofit: Retrofit): LeagueApi =
        retrofit.create(LeagueApi::class.java)

    @Provides
    @Singleton
    fun provideDataStore(@ApplicationContext context: Context) =
        FollowedPlayersDataStore(context)

}
