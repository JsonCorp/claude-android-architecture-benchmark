package com.englishai.domain.model

data class ChatMessage(
    val id: Int,
    val sender: MessageSender,
    val text: String,
    val translation: String? = null,
    val correction: Correction? = null,
)

enum class MessageSender { AI, USER }

data class Correction(val fixed: String, val note: String)

data class DailyPhrase(
    val english: String,
    val korean: String,
    val tag: String,
    val example: String,
    val isSaved: Boolean = false,
)

object PhrasesData {
    val phrases = listOf(
        DailyPhrase("Let me get back to you on that.", "그건 다시 알려드릴게요.", "회의",
            "We don't have the numbers yet — let me get back to you on that."),
        DailyPhrase("I'm on it.", "지금 처리하고 있어요.", "업무",
            "Don't worry, I'm on it right now."),
        DailyPhrase("Could you walk me through it?", "하나씩 설명해 주실 수 있나요?", "회의",
            "Could you walk me through the new deployment process?"),
        DailyPhrase("It slipped my mind.", "깜빡했어요.", "일상",
            "Sorry I forgot to send the report — it completely slipped my mind."),
        DailyPhrase("That's a fair point.", "일리 있는 지적이에요.", "회의",
            "That's a fair point. Let's reconsider the timeline."),
    )
}

object ToeicData {
    val questions = listOf(
        TestQuestion(
            prompt = "단문 빈칸 — PART 5",
            sentence = "The marketing team _____ the campaign by next Friday.",
            isAudio = false,
            options = listOf(
                TestOption("A", "will have completed"),
                TestOption("B", "completes"),
                TestOption("C", "has completed"),
                TestOption("D", "completing"),
            ),
            correctId = "A",
            explanation = "\"by next Friday\" 미래 완료 — will have + p.p."
        ),
        TestQuestion(
            prompt = "어휘 — PART 5",
            sentence = "Please _____ to the attached file for further details.",
            isAudio = false,
            options = listOf(
                TestOption("A", "remind"),
                TestOption("B", "refer"),
                TestOption("C", "review"),
                TestOption("D", "reply"),
            ),
            correctId = "B",
            explanation = "\"refer to ~\" 는 토익 단골 표현이에요."
        ),
        TestQuestion(
            prompt = "문맥 문법 — PART 6",
            sentence = "Although the proposal seemed promising, the committee decided _____ it.",
            isAudio = false,
            options = listOf(
                TestOption("A", "reject"),
                TestOption("B", "rejecting"),
                TestOption("C", "to reject"),
                TestOption("D", "rejected"),
            ),
            correctId = "C",
            explanation = "decide + to부정사."
        ),
    )
}
