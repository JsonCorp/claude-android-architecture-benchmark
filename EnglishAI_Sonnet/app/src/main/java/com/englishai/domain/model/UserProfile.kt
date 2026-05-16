package com.englishai.domain.model

data class UserProfile(
    val name: String = "",
    val goal: GoalType = GoalType.NONE,
    val job: JobType = JobType.NONE,
    val situations: List<SituationType> = emptyList(),
    val level: EnglishLevel = EnglishLevel.B1,
    val isOnboardingComplete: Boolean = false,
    val streakDays: Int = 0,
)

enum class GoalType(val label: String, val sub: String, val emoji: String) {
    NONE("", "", ""),
    WORK("업무에 영어가 필요해요", "회의, 이메일, 동료와 대화", "💼"),
    TRAVEL("여행에서 자유롭고 싶어요", "현지 사람과 자연스럽게", "✈️"),
    CAREER("커리어를 넓히고 싶어요", "이직, 글로벌 기회", "🚀"),
    STUDY("시험 / 자격증 준비", "TOEIC, OPIc, IELTS", "🎓"),
    FUN("그냥 잘하고 싶어요", "미디어, 자기계발", "🎬"),
}

enum class JobType(val label: String, val emoji: String) {
    NONE("", ""),
    DEV("개발자 / 엔지니어", "⌨️"),
    PM("기획 / PM / 마케팅", "📊"),
    DESIGN("디자인 / 크리에이티브", "🎨"),
    BIZ("영업 / 비즈니스", "🤝"),
    STUDENT("학생", "📚"),
    OTHER("그 외", "✦"),
}

enum class SituationType(val label: String, val emoji: String) {
    MEETING("회의 / 발표", "🎙"),
    SMALLTALK("스몰토크 / 동료와 대화", "☕"),
    EMAIL("이메일 / 메시지", "✉️"),
    INTERVIEW("면접 / 1:1 미팅", "💬"),
    TRAVEL("여행 / 일상 회화", "✈️"),
    MEDIA("뉴스 / 팟캐스트 듣기", "🎧"),
}

enum class EnglishLevel(val code: String, val label: String) {
    A1("A1", "Beginner"),
    A2("A2", "Elementary"),
    B1("B1", "Intermediate"),
    B2("B2", "Upper-Intermediate"),
    C1("C1", "Advanced"),
    C2("C2", "Proficient"),
}
