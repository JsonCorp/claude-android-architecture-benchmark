package com.englishai.domain.model

data class TestQuestion(
    val prompt: String,
    val sentence: String,
    val isAudio: Boolean,
    val options: List<TestOption>,
    val correctId: String,
    val explanation: String,
)

data class TestOption(val id: String, val text: String)

object LevelTestData {
    val questions = listOf(
        TestQuestion(
            prompt = "가장 자연스러운 문장을 골라주세요.",
            sentence = "Which sounds most natural?",
            isAudio = false,
            options = listOf(
                TestOption("A", "I very like coffee in the morning."),
                TestOption("B", "I really love coffee in the morning."),
                TestOption("C", "I am liking coffee in morning."),
            ),
            correctId = "B",
            explanation = "\"really love\"가 가장 자연스러운 표현이에요."
        ),
        TestQuestion(
            prompt = "빈칸에 알맞은 표현은?",
            sentence = "I _____ working from home for 3 years.",
            isAudio = false,
            options = listOf(
                TestOption("A", "have been"),
                TestOption("B", "am"),
                TestOption("C", "was"),
            ),
            correctId = "A",
            explanation = "\"for 3 years\"와 함께 현재완료진행형 have been을 써요."
        ),
        TestQuestion(
            prompt = "들은 문장과 가장 가까운 의미는?",
            sentence = "🔊  \"Could you walk me through it?\"",
            isAudio = true,
            options = listOf(
                TestOption("A", "함께 걸어가 줄 수 있나요?"),
                TestOption("B", "하나씩 설명해 주실 수 있나요?"),
                TestOption("C", "그것을 가져다 줄 수 있나요?"),
            ),
            correctId = "B",
            explanation = "walk someone through는 단계별로 설명해주다는 뜻이에요."
        ),
    )
}
