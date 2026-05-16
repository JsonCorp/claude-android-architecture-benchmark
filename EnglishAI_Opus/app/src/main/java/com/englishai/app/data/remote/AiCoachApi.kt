package com.englishai.app.data.remote

import com.englishai.app.domain.model.DiaryAnalysis
import com.englishai.app.domain.model.DiaryFix
import com.englishai.app.domain.model.DiaryTakeaway
import com.englishai.app.domain.model.Level
import com.englishai.app.domain.model.LevelPlanRow
import com.englishai.app.domain.model.LevelResult
import com.englishai.app.domain.model.ShadowingScore
import kotlinx.coroutines.delay
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Mock remote service. In a real implementation this would hit an LLM API or
 * dedicated language-tutor backend.
 */
@Singleton
class AiCoachApi @Inject constructor() {

    suspend fun evaluateLevel(correctCount: Int, name: String): LevelResult {
        delay(SIM_DELAY)
        val level = when {
            correctCount >= 3 -> Level.B2
            correctCount >= 2 -> Level.B1
            correctCount >= 1 -> Level.A2
            else -> Level.A1
        }
        val display = if (name.isBlank()) "Jay" else name
        return LevelResult(
            level = level,
            strengthLine = "${display}님은 일상 대화는 자신있고,",
            weaknessLine = "업무 표현에서 자연스러움을 더 키울 수 있어요.",
            plan = listOf(
                LevelPlanRow("하루 목표", "15분", "회화 + 표현 1세트"),
                LevelPlanRow("집중 영역", "업무 회화", "회의, 이메일, 동료와 대화"),
                LevelPlanRow("주제", "개발자 일상", "코드 리뷰, 데일리 스탠드업"),
            ),
        )
    }

    suspend fun scoreShadowing(): ShadowingScore {
        delay(SIM_DELAY)
        return ShadowingScore(
            total = 87,
            pace = 92,
            intonation = 84,
            stress = 78,
            natural = 90,
            feedback = "\"working\"의 강세를 조금 더 주면 훨씬 자연스러워요.",
        )
    }

    suspend fun analyzeDiary(text: String): DiaryAnalysis {
        delay(SIM_DELAY)
        val grammar = mutableListOf<DiaryFix>()
        if (text.contains("discuss about", ignoreCase = true)) {
            grammar += DiaryFix(
                from = "discuss about",
                to = "discussed",
                note = "\"discuss\"는 타동사라 about이 안 들어가요. 그리고 과거 시제로!",
            )
        }
        val expressions = mutableListOf<DiaryFix>()
        if (text.contains("little tired", ignoreCase = true)) {
            expressions += DiaryFix(
                from = "I felt little tired",
                to = "I felt a bit drained",
                note = "회의 후 피곤한 느낌엔 \"drained\"가 더 자연스러워요.",
            )
        }
        val takeaway = if (grammar.isNotEmpty()) {
            DiaryTakeaway(
                title = "discuss + 목적어 (about ❌)",
                sub = "내일 회화 카드에서 한 번 더 만나볼게요.",
            )
        } else null
        return DiaryAnalysis(grammar, expressions, takeaway)
    }

    suspend fun replyTo(text: String): String {
        delay(SIM_DELAY)
        return "Got it — \"$text\" sounds good. What else?"
    }

    private companion object {
        const val SIM_DELAY = 350L
    }
}
