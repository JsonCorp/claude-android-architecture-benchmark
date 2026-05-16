package com.englishai.app.data.repository

import com.englishai.app.data.local.UserPreferences
import com.englishai.app.domain.model.UserProfile
import com.englishai.app.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepositoryImpl @Inject constructor(
    private val prefs: UserPreferences,
) : UserRepository {
    override val profile: Flow<UserProfile> = prefs.profile
    override suspend fun saveName(name: String) = prefs.setName(name).let {}
    override suspend fun saveGoal(goalId: String) = prefs.setGoal(goalId).let {}
    override suspend fun saveJob(jobId: String) = prefs.setJob(jobId).let {}
    override suspend fun saveSituations(situationIds: Set<String>) =
        prefs.setSituations(situationIds).let {}
    override suspend fun saveLevel(levelCode: String) = prefs.setLevel(levelCode).let {}
    override suspend fun markOnboardingCompleted() = prefs.setOnboarded(true).let {}
    override suspend fun reset() = prefs.clear().let {}
}
