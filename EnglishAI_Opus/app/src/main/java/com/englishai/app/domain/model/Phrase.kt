package com.englishai.app.domain.model

data class Phrase(
    val id: String,
    val en: String,
    val ko: String,
    val tag: String,
    val example: String,
    val saved: Boolean = false,
)
