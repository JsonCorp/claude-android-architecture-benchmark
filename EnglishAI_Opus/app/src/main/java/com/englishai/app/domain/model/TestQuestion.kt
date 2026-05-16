package com.englishai.app.domain.model

data class TestQuestion(
    val index: Int,
    val prompt: String,
    val en: String,
    val isAudio: Boolean,
    val options: List<TestOption>,
    val correctId: String,
)

data class TestOption(val id: String, val text: String)
