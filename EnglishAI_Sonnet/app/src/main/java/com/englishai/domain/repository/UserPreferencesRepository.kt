package com.englishai.domain.repository

import com.englishai.domain.model.EnglishLevel
import com.englishai.domain.model.GoalType
import com.englishai.domain.model.JobType
import com.englishai.domain.model.SituationType
import com.englishai.domain.model.UserProfile
import kotlinx.coroutines.flow.Flow

interface UserPreferencesRepository {
    fun getUserProfile(): Flow<UserProfile>
    suspend fun saveName(name: String)
    suspend fun saveGoal(goal: GoalType)
    suspend fun saveJob(job: JobType)
    suspend fun saveSituations(situations: List<SituationType>)
    suspend fun saveLevel(level: EnglishLevel)
    suspend fun completeOnboarding()
    suspend fun resetOnboarding()
}
