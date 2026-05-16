package com.englishai.app.domain.repository

import com.englishai.app.domain.model.ChatMessage
import kotlinx.coroutines.flow.Flow

interface ChatRepository {
    val messages: Flow<List<ChatMessage>>
    suspend fun sendUserMessage(text: String)
    suspend fun loadInitialScript()
    suspend fun reset()
}
