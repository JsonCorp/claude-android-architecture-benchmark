package com.englishai.app.domain.model

enum class Goal(val id: String, val emoji: String, val label: String, val sub: String) {
    WORK("work", "💼", "업무에 영어가 필요해요", "회의, 이메일, 동료와 대화"),
    TRAVEL("travel", "✈️", "여행에서 자유롭고 싶어요", "현지 사람과 자연스럽게"),
    CAREER("career", "🚀", "커리어를 넓히고 싶어요", "이직, 글로벌 기회"),
    STUDY("study", "🎓", "시험 / 자격증 준비", "TOEIC, OPIc, IELTS"),
    FUN("fun", "🎬", "그냥 잘하고 싶어요", "미디어, 자기계발");

    companion object {
        fun fromId(id: String?): Goal? = entries.firstOrNull { it.id == id }
    }
}
