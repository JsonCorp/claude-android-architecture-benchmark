package com.englishai.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.englishai.domain.model.EnglishLevel
import com.englishai.domain.model.GoalType
import com.englishai.domain.model.JobType
import com.englishai.domain.model.SituationType
import com.englishai.domain.model.UserProfile
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore("user_prefs")

@Singleton
class UserPreferencesDataStore @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    private object Keys {
        val NAME = stringPreferencesKey("name")
        val GOAL = stringPreferencesKey("goal")
        val JOB = stringPreferencesKey("job")
        val SITUATIONS = stringSetPreferencesKey("situations")
        val LEVEL = stringPreferencesKey("level")
        val ONBOARDING_COMPLETE = booleanPreferencesKey("onboarding_complete")
        val STREAK_DAYS = intPreferencesKey("streak_days")
    }

    val userProfile: Flow<UserProfile> = context.dataStore.data.map { prefs ->
        UserProfile(
            name = prefs[Keys.NAME] ?: "",
            goal = prefs[Keys.GOAL]?.let { GoalType.valueOf(it) } ?: GoalType.NONE,
            job = prefs[Keys.JOB]?.let { JobType.valueOf(it) } ?: JobType.NONE,
            situations = prefs[Keys.SITUATIONS]
                ?.mapNotNull { runCatching { SituationType.valueOf(it) }.getOrNull() }
                ?: emptyList(),
            level = prefs[Keys.LEVEL]?.let { EnglishLevel.valueOf(it) } ?: EnglishLevel.B1,
            isOnboardingComplete = prefs[Keys.ONBOARDING_COMPLETE] ?: false,
            streakDays = prefs[Keys.STREAK_DAYS] ?: 0,
        )
    }

    suspend fun saveName(name: String) {
        context.dataStore.edit { it[Keys.NAME] = name }
    }

    suspend fun saveGoal(goal: GoalType) {
        context.dataStore.edit { it[Keys.GOAL] = goal.name }
    }

    suspend fun saveJob(job: JobType) {
        context.dataStore.edit { it[Keys.JOB] = job.name }
    }

    suspend fun saveSituations(situations: List<SituationType>) {
        context.dataStore.edit { it[Keys.SITUATIONS] = situations.map { s -> s.name }.toSet() }
    }

    suspend fun saveLevel(level: EnglishLevel) {
        context.dataStore.edit { it[Keys.LEVEL] = level.name }
    }

    suspend fun completeOnboarding() {
        context.dataStore.edit {
            it[Keys.ONBOARDING_COMPLETE] = true
            it[Keys.STREAK_DAYS] = 1
        }
    }

    suspend fun resetOnboarding() {
        context.dataStore.edit { it.clear() }
    }
}
