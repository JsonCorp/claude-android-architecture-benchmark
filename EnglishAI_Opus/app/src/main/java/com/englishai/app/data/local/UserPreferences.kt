package com.englishai.app.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.englishai.app.domain.model.UserProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore by preferencesDataStore(name = "user_prefs")

@Singleton
class UserPreferences @Inject constructor(
    private val context: Context,
) {
    private object Keys {
        val NAME = stringPreferencesKey("name")
        val GOAL = stringPreferencesKey("goal")
        val JOB = stringPreferencesKey("job")
        val SITUATIONS = stringSetPreferencesKey("situations")
        val LEVEL = stringPreferencesKey("level")
        val ONBOARDED = booleanPreferencesKey("onboarded")
    }

    val profile: Flow<UserProfile> = context.dataStore.data.map { p ->
        UserProfile(
            name = p[Keys.NAME].orEmpty(),
            goalId = p[Keys.GOAL],
            jobId = p[Keys.JOB],
            situationIds = p[Keys.SITUATIONS].orEmpty(),
            levelCode = p[Keys.LEVEL],
            onboardingCompleted = p[Keys.ONBOARDED] == true,
        )
    }

    suspend fun setName(name: String) = context.dataStore.edit { it[Keys.NAME] = name }
    suspend fun setGoal(id: String) = context.dataStore.edit { it[Keys.GOAL] = id }
    suspend fun setJob(id: String) = context.dataStore.edit { it[Keys.JOB] = id }
    suspend fun setSituations(ids: Set<String>) =
        context.dataStore.edit { it[Keys.SITUATIONS] = ids }
    suspend fun setLevel(code: String) = context.dataStore.edit { it[Keys.LEVEL] = code }
    suspend fun setOnboarded(value: Boolean) =
        context.dataStore.edit { it[Keys.ONBOARDED] = value }
    suspend fun clear() = context.dataStore.edit { it.clear() }
}
