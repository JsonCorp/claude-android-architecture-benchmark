package com.englishai.app.domain.model

data class ChatMessage(
    val id: Long,
    val who: Sender,
    val text: String,
    val ko: String? = null,
    val correction: Correction? = null,
) {
    enum class Sender { AI, USER }
}

data class Correction(val fixed: String, val note: String)
