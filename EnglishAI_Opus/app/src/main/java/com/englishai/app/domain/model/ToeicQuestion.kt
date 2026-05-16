package com.englishai.app.domain.model

data class ToeicQuestion(
    val part: String,
    val type: String,
    val stem: String,
    val options: List<ToeicOption>,
    val correctId: String,
    val note: String,
)

data class ToeicOption(val id: String, val text: String)
