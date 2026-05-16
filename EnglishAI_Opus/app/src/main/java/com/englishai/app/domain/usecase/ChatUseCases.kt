package com.englishai.app.domain.usecase

import com.englishai.app.domain.model.ChatMessage
import com.englishai.app.domain.repository.ChatRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveChatUseCase @Inject constructor(private val repo: ChatRepository) {
    operator fun invoke(): Flow<List<ChatMessage>> = repo.messages
}

class LoadInitialChatUseCase @Inject constructor(private val repo: ChatRepository) {
    suspend operator fun invoke() = repo.loadInitialScript()
}

class SendChatMessageUseCase @Inject constructor(private val repo: ChatRepository) {
    suspend operator fun invoke(text: String) = repo.sendUserMessage(text)
}
