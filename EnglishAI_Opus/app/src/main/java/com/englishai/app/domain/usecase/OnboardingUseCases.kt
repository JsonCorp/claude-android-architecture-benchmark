package com.englishai.app.domain.usecase

import com.englishai.app.domain.repository.UserRepository
import javax.inject.Inject

class SaveNameUseCase @Inject constructor(private val repo: UserRepository) {
    suspend operator fun invoke(name: String) = repo.saveName(name.trim())
}

class SaveGoalUseCase @Inject constructor(private val repo: UserRepository) {
    suspend operator fun invoke(goalId: String) = repo.saveGoal(goalId)
}

class SaveJobUseCase @Inject constructor(private val repo: UserRepository) {
    suspend operator fun invoke(jobId: String) = repo.saveJob(jobId)
}

class SaveSituationsUseCase @Inject constructor(private val repo: UserRepository) {
    suspend operator fun invoke(ids: Set<String>) = repo.saveSituations(ids)
}

class CompleteOnboardingUseCase @Inject constructor(private val repo: UserRepository) {
    suspend operator fun invoke() = repo.markOnboardingCompleted()
}

class ResetOnboardingUseCase @Inject constructor(private val repo: UserRepository) {
    suspend operator fun invoke() = repo.reset()
}
