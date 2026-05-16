package com.englishai.app.data.local

import com.englishai.app.domain.model.Correction
import com.englishai.app.domain.model.ChatMessage
import com.englishai.app.domain.model.Phrase
import com.englishai.app.domain.model.ShadowingSentence
import com.englishai.app.domain.model.TestOption
import com.englishai.app.domain.model.TestQuestion
import com.englishai.app.domain.model.ToeicOption
import com.englishai.app.domain.model.ToeicQuestion
import javax.inject.Inject
import javax.inject.Singleton

/** Static seed data — mirrors what the html mock would request from an API. */
@Singleton
class StaticContentSource @Inject constructor() {

    fun testQuestions(): List<TestQuestion> = listOf(
        TestQuestion(
            index = 0,
            prompt = "가장 자연스러운 문장을 골라주세요.",
            en = "Which sounds most natural?",
            isAudio = false,
            options = listOf(
                TestOption("a", "I very like coffee in the morning."),
                TestOption("b", "I really love coffee in the morning."),
                TestOption("c", "I am liking coffee in morning."),
            ),
            correctId = "b",
        ),
        TestQuestion(
            index = 1,
            prompt = "빈칸에 알맞은 표현은?",
            en = "I _____ working from home for 3 years.",
            isAudio = false,
            options = listOf(
                TestOption("a", "have been"),
                TestOption("b", "am"),
                TestOption("c", "was"),
            ),
            correctId = "a",
        ),
        TestQuestion(
            index = 2,
            prompt = "들은 문장과 가장 가까운 의미는?",
            en = "Could you walk me through it?",
            isAudio = true,
            options = listOf(
                TestOption("a", "함께 걸어가 줄 수 있나요?"),
                TestOption("b", "하나씩 설명해 주실 수 있나요?"),
                TestOption("c", "그것을 가져다 줄 수 있나요?"),
            ),
            correctId = "b",
        ),
    )

    fun chatScript(): List<ChatMessage> = listOf(
        ChatMessage(1, ChatMessage.Sender.AI, "Morning Jay. Ready for today's standup practice?", ko = "오늘 스탠드업 연습 준비됐어요?"),
        ChatMessage(2, ChatMessage.Sender.USER, "Yes, I am ready."),
        ChatMessage(3, ChatMessage.Sender.AI, "Great. Tell me what you worked on yesterday.", ko = "어제 뭐 했는지 말해주세요."),
        ChatMessage(
            4, ChatMessage.Sender.USER, "I very fix bug on login page.",
            correction = Correction(
                fixed = "I fixed a bug on the login page.",
                note = "\"very fix\" → 과거형 동사로. 관사 \"a / the\" 잊지 마세요.",
            ),
        ),
        ChatMessage(5, ChatMessage.Sender.AI, "Nice. And what's on your plate today?", ko = "오늘은 뭐 할 거예요?"),
    )

    fun phrases(): List<Phrase> = listOf(
        Phrase("p1", "Let me get back to you on that.", "그건 다시 알려드릴게요.", "회의",
            example = "We don't have the numbers yet — let me get back to you on that.", saved = false),
        Phrase("p2", "I'm on it.", "지금 처리하고 있어요.", "업무",
            example = "Don't worry about the report — I'm on it.", saved = true),
        Phrase("p3", "Could you walk me through it?", "하나씩 설명해 주실 수 있나요?", "회의",
            example = "I'm not familiar with this flow — could you walk me through it?", saved = false),
        Phrase("p4", "It slipped my mind.", "깜빡했어요.", "일상",
            example = "Sorry I missed it — it slipped my mind.", saved = false),
        Phrase("p5", "That's a fair point.", "일리 있는 지적이에요.", "회의",
            example = "That's a fair point — let's think about it.", saved = false),
    )

    fun shadowingSentence(index: Int): ShadowingSentence = ShadowingSentence(
        index = index,
        total = 5,
        sentence = "I've been working on this feature for the past few days.",
        highlight = "working on",
        tip = "업무 진행 상황을 자연스럽게 말할 때 쓰는 현재완료진행형이에요.",
    )

    fun toeicQuestions(): List<ToeicQuestion> = listOf(
        ToeicQuestion(
            "PART 5", "단문 빈칸",
            "The marketing team _____ the campaign by next Friday.",
            listOf(
                ToeicOption("A", "will have completed"),
                ToeicOption("B", "completes"),
                ToeicOption("C", "has completed"),
                ToeicOption("D", "completing"),
            ),
            correctId = "A",
            note = "\"by next Friday\" 미래 완료 — will have + p.p.",
        ),
        ToeicQuestion(
            "PART 5", "어휘",
            "Please _____ to the attached file for further details.",
            listOf(
                ToeicOption("A", "remind"),
                ToeicOption("B", "refer"),
                ToeicOption("C", "review"),
                ToeicOption("D", "reply"),
            ),
            correctId = "B",
            note = "\"refer to ~\" 는 토익 단골 표현이에요.",
        ),
        ToeicQuestion(
            "PART 6", "문맥 문법",
            "Although the proposal seemed promising, the committee decided _____ it.",
            listOf(
                ToeicOption("A", "reject"),
                ToeicOption("B", "rejecting"),
                ToeicOption("C", "to reject"),
                ToeicOption("D", "rejected"),
            ),
            correctId = "C",
            note = "decide + to부정사.",
        ),
    )
}
