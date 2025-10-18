package ir.miare.androidcodechallenge.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import ir.miare.androidcodechallenge.data.util.Constants
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FollowedPlayersDataStore @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val Context.dataStore by preferencesDataStore(Constants.DATASTORE_NAME)

    private val followNames = stringSetPreferencesKey(Constants.FOLLOW_NAME)

    val followedNames: Flow<Set<String>>
        get() = context.dataStore.data.map { it[followNames] ?: emptySet() }

    suspend fun toggleFollow(playerName: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[followNames] ?: emptySet()
            prefs[followNames] =
                if (playerName in current) current - playerName else current + playerName
        }
    }
}