package com.englishai.app.domain.usecase

import com.englishai.app.domain.model.DiaryAnalysis
import com.englishai.app.domain.model.Phrase
import com.englishai.app.domain.model.ShadowingScore
import com.englishai.app.domain.model.ShadowingSentence
import com.englishai.app.domain.model.ToeicQuestion
import com.englishai.app.domain.repository.LearningRepository
import javax.inject.Inject

class GetPhrasesUseCase @Inject constructor(private val repo: LearningRepository) {
    operator fun invoke(): List<Phrase> = repo.phrases()
}

class GetShadowingSentenceUseCase @Inject constructor(private val repo: LearningRepository) {
    operator fun invoke(index: Int): ShadowingSentence = repo.shadowingSentence(index)
}

class ScoreShadowingUseCase @Inject constructor(private val repo: LearningRepository) {
    suspend operator fun invoke(sentenceIndex: Int): ShadowingScore = repo.scoreShadowing(sentenceIndex)
}

class GetToeicQuestionsUseCase @Inject constructor(private val repo: LearningRepository) {
    operator fun invoke(): List<ToeicQuestion> = repo.toeicQuestions()
}

class AnalyzeDiaryUseCase @Inject constructor(private val repo: LearningRepository) {
    suspend operator fun invoke(text: String): DiaryAnalysis = repo.analyzeDiary(text)
}
