package com.englishai.app.domain.model

enum class HomeFeature(val key: String, val emoji: String, val title: String, val sub: String) {
    CHAT("chat", "💬", "회화 시작", "AI와 대화"),
    SHADOWING("shadow", "🎤", "쉐도잉", "발음 연습"),
    TOEIC("toeic", "📝", "Daily TOEIC", "B1 맞춤 10문제"),
    DIARY("diary", "✏️", "영어 일기", "오늘의 글"),
    PHRASES("phrases", "✨", "오늘 표현", "5문장");

    companion object {
        fun fromKey(key: String?): HomeFeature? = entries.firstOrNull { it.key == key }
    }
}
