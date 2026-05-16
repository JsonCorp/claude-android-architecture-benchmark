package com.englishai.app.domain.repository

import com.englishai.app.domain.model.DiaryAnalysis
import com.englishai.app.domain.model.LevelResult
import com.englishai.app.domain.model.Phrase
import com.englishai.app.domain.model.ShadowingScore
import com.englishai.app.domain.model.ShadowingSentence
import com.englishai.app.domain.model.TestQuestion
import com.englishai.app.domain.model.ToeicQuestion

interface LearningRepository {
    fun testQuestions(): List<TestQuestion>
    suspend fun evaluateLevel(answers: List<String?>, name: String): LevelResult
    fun phrases(): List<Phrase>
    fun shadowingSentence(index: Int): ShadowingSentence
    suspend fun scoreShadowing(sentenceIndex: Int): ShadowingScore
    fun toeicQuestions(): List<ToeicQuestion>
    suspend fun analyzeDiary(text: String): DiaryAnalysis
}
