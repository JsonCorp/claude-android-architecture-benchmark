package com.englishai.app.data.repository

import com.englishai.app.data.local.StaticContentSource
import com.englishai.app.data.remote.AiCoachApi
import com.englishai.app.domain.model.ChatMessage
import com.englishai.app.domain.repository.ChatRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ChatRepositoryImpl @Inject constructor(
    private val static: StaticContentSource,
    private val api: AiCoachApi,
) : ChatRepository {

    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    override val messages: StateFlow<List<ChatMessage>> = _messages

    override suspend fun loadInitialScript() {
        if (_messages.value.isEmpty()) {
            _messages.value = static.chatScript().take(3)
        }
    }

    override suspend fun sendUserMessage(text: String) {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) return
        val userMsg = ChatMessage(
            id = System.currentTimeMillis(),
            who = ChatMessage.Sender.USER,
            text = trimmed,
        )
        _messages.update { it + userMsg }
        val reply = api.replyTo(trimmed)
        _messages.update {
            it + ChatMessage(
                id = System.currentTimeMillis(),
                who = ChatMessage.Sender.AI,
                text = reply,
            )
        }
    }

    override suspend fun reset() {
        _messages.value = emptyList()
    }
}
