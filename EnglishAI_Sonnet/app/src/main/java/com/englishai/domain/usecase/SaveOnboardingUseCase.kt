package com.englishai.domain.usecase

import com.englishai.domain.model.EnglishLevel
import com.englishai.domain.model.GoalType
import com.englishai.domain.model.JobType
import com.englishai.domain.model.SituationType
import com.englishai.domain.repository.UserPreferencesRepository
import javax.inject.Inject

class SaveNameUseCase @Inject constructor(private val repository: UserPreferencesRepository) {
    suspend operator fun invoke(name: String) = repository.saveName(name)
}

class SaveGoalUseCase @Inject constructor(private val repository: UserPreferencesRepository) {
    suspend operator fun invoke(goal: GoalType) = repository.saveGoal(goal)
}

class SaveJobUseCase @Inject constructor(private val repository: UserPreferencesRepository) {
    suspend operator fun invoke(job: JobType) = repository.saveJob(job)
}

class SaveSituationsUseCase @Inject constructor(private val repository: UserPreferencesRepository) {
    suspend operator fun invoke(situations: List<SituationType>) = repository.saveSituations(situations)
}

class SaveLevelUseCase @Inject constructor(private val repository: UserPreferencesRepository) {
    suspend operator fun invoke(level: EnglishLevel) = repository.saveLevel(level)
}

class CompleteOnboardingUseCase @Inject constructor(private val repository: UserPreferencesRepository) {
    suspend operator fun invoke() = repository.completeOnboarding()
}

class ResetOnboardingUseCase @Inject constructor(private val repository: UserPreferencesRepository) {
    suspend operator fun invoke() = repository.resetOnboarding()
}
