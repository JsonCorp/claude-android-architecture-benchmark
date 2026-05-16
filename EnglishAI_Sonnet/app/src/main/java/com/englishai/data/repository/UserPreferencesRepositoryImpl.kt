package com.englishai.data.repository

import com.englishai.data.local.UserPreferencesDataStore
import com.englishai.domain.model.EnglishLevel
import com.englishai.domain.model.GoalType
import com.englishai.domain.model.JobType
import com.englishai.domain.model.SituationType
import com.englishai.domain.model.UserProfile
import com.englishai.domain.repository.UserPreferencesRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UserPreferencesRepositoryImpl @Inject constructor(
    private val dataStore: UserPreferencesDataStore,
) : UserPreferencesRepository {

    override fun getUserProfile(): Flow<UserProfile> = dataStore.userProfile

    override suspend fun saveName(name: String) = dataStore.saveName(name)

    override suspend fun saveGoal(goal: GoalType) = dataStore.saveGoal(goal)

    override suspend fun saveJob(job: JobType) = dataStore.saveJob(job)

    override suspend fun saveSituations(situations: List<SituationType>) =
        dataStore.saveSituations(situations)

    override suspend fun saveLevel(level: EnglishLevel) = dataStore.saveLevel(level)

    override suspend fun completeOnboarding() = dataStore.completeOnboarding()

    override suspend fun resetOnboarding() = dataStore.resetOnboarding()
}
