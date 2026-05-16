package com.englishai.app.domain.model

data class ShadowingSentence(
    val index: Int,
    val total: Int,
    val sentence: String,
    val highlight: String,
    val tip: String,
)

data class ShadowingScore(
    val total: Int,
    val pace: Int,
    val intonation: Int,
    val stress: Int,
    val natural: Int,
    val feedback: String,
)
