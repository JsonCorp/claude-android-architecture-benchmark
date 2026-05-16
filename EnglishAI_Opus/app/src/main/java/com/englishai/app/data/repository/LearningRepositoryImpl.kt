package com.englishai.app.data.repository

import com.englishai.app.data.local.StaticContentSource
import com.englishai.app.data.remote.AiCoachApi
import com.englishai.app.domain.model.DiaryAnalysis
import com.englishai.app.domain.model.LevelResult
import com.englishai.app.domain.model.Phrase
import com.englishai.app.domain.model.ShadowingScore
import com.englishai.app.domain.model.ShadowingSentence
import com.englishai.app.domain.model.TestQuestion
import com.englishai.app.domain.model.ToeicQuestion
import com.englishai.app.domain.repository.LearningRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LearningRepositoryImpl @Inject constructor(
    private val static: StaticContentSource,
    private val api: AiCoachApi,
) : LearningRepository {

    override fun testQuestions(): List<TestQuestion> = static.testQuestions()

    override suspend fun evaluateLevel(answers: List<String?>, name: String): LevelResult {
        val questions = static.testQuestions()
        val correct = questions.withIndex().count { (i, q) ->
            answers.getOrNull(i) == q.correctId
        }
        return api.evaluateLevel(correct, name)
    }

    override fun phrases(): List<Phrase> = static.phrases()

    override fun shadowingSentence(index: Int): ShadowingSentence =
        static.shadowingSentence(index)

    override suspend fun scoreShadowing(sentenceIndex: Int): ShadowingScore =
        api.scoreShadowing()

    override fun toeicQuestions(): List<ToeicQuestion> = static.toeicQuestions()

    override suspend fun analyzeDiary(text: String): DiaryAnalysis = api.analyzeDiary(text)
}
