package com.englishai.app.domain.model

enum class Level(val code: String, val label: String, val ordinalIndex: Int) {
    A1("A1", "Beginner", 0),
    A2("A2", "Elementary", 1),
    B1("B1", "Intermediate", 2),
    B2("B2", "Upper-Intermediate", 3),
    C1("C1", "Advanced", 4),
    C2("C2", "Proficient", 5);

    companion object {
        fun fromCode(code: String): Level = entries.firstOrNull { it.code == code } ?: B1
    }
}

data class LevelResult(
    val level: Level,
    val strengthLine: String,
    val weaknessLine: String,
    val plan: List<LevelPlanRow>,
)

data class LevelPlanRow(val key: String, val value: String, val sub: String)
