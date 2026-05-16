package com.englishai.app.domain.usecase

import com.englishai.app.domain.model.LevelResult
import com.englishai.app.domain.model.TestQuestion
import com.englishai.app.domain.repository.LearningRepository
import com.englishai.app.domain.repository.UserRepository
import javax.inject.Inject

class GetTestQuestionsUseCase @Inject constructor(
    private val repo: LearningRepository,
) {
    operator fun invoke(): List<TestQuestion> = repo.testQuestions()
}

class EvaluateLevelUseCase @Inject constructor(
    private val learning: LearningRepository,
    private val user: UserRepository,
) {
    suspend operator fun invoke(answers: List<String?>, name: String): LevelResult {
        val result = learning.evaluateLevel(answers, name)
        user.saveLevel(result.level.code)
        return result
    }
}
