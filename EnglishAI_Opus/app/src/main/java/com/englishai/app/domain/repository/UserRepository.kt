package com.englishai.app.domain.repository

import com.englishai.app.domain.model.UserProfile
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    val profile: Flow<UserProfile>
    suspend fun saveName(name: String)
    suspend fun saveGoal(goalId: String)
    suspend fun saveJob(jobId: String)
    suspend fun saveSituations(situationIds: Set<String>)
    suspend fun saveLevel(levelCode: String)
    suspend fun markOnboardingCompleted()
    suspend fun reset()
}
