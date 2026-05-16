package com.englishai.app.domain.model

enum class Situation(val id: String, val emoji: String, val label: String) {
    MEETING("meeting", "🎙", "회의 / 발표"),
    SMALLTALK("smalltalk", "☕", "스몰토크 / 동료와 대화"),
    EMAIL("email", "✉️", "이메일 / 메시지"),
    INTERVIEW("interview", "💬", "면접 / 1:1 미팅"),
    TRAVEL("travel", "✈️", "여행 / 일상 회화"),
    MEDIA("media", "🎧", "뉴스 / 팟캐스트 듣기");

    companion object {
        fun fromIds(ids: Collection<String>): List<Situation> =
            ids.mapNotNull { id -> entries.firstOrNull { it.id == id } }
    }
}
