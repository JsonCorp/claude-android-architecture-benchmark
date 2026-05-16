package com.englishai.app.domain.model

enum class JobRole(val id: String, val emoji: String, val label: String) {
    DEV("dev", "⌨️", "개발자 / 엔지니어"),
    PM("pm", "📊", "기획 / PM / 마케팅"),
    DESIGN("design", "🎨", "디자인 / 크리에이티브"),
    BIZ("biz", "🤝", "영업 / 비즈니스"),
    STUDENT("student", "📚", "학생"),
    OTHER("other", "✦", "그 외");

    companion object {
        fun fromId(id: String?): JobRole? = entries.firstOrNull { it.id == id }
    }
}
