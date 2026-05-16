package com.englishai.presentation.features.chat

import androidx.lifecycle.ViewModel
import com.englishai.domain.model.ChatMessage
import com.englishai.domain.model.Correction
import com.englishai.domain.model.MessageSender
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

private val CHAT_SCRIPT = listOf(
    ChatMessage(0, MessageSender.AI, "Morning Jay. Ready for today's standup practice?", ko = "오늘 스탠드업 연습 준비됐어요?"),
    ChatMessage(1, MessageSender.USER, "Yes, I am ready."),
    ChatMessage(2, MessageSender.AI, "Great. Tell me what you worked on yesterday.", ko = "어제 뭐 했는지 말해주세요."),
    ChatMessage(3, MessageSender.USER, "I very fix bug on login page.",
        correction = Correction("I fixed a bug on the login page.", "\"very fix\" → 과거형 동사로. 관사 \"a / the\" 잊지 마세요.")),
    ChatMessage(4, MessageSender.AI, "Nice. And what's on your plate today?", ko = "오늘은 뭐 할 거예요?"),
)

private fun ChatMessage(id: Int, sender: MessageSender, text: String, ko: String? = null, correction: Correction? = null) =
    com.englishai.domain.model.ChatMessage(id, sender, text, ko, correction)

data class ChatUiState(
    val visibleMessages: List<ChatMessage> = emptyList(),
    val inputText: String = "",
    val showSuggestions: Boolean = false,
)

@HiltViewModel
class ChatViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow(ChatUiState(visibleMessages = CHAT_SCRIPT.take(3)))
    val state = _state.asStateFlow()

    fun sendOrAdvance() {
        _state.update { current ->
            val nextCount = current.visibleMessages.size + 1
            if (nextCount <= CHAT_SCRIPT.size) {
                current.copy(
                    visibleMessages = CHAT_SCRIPT.take(nextCount),
                    inputText = "",
                    showSuggestions = nextCount == CHAT_SCRIPT.size,
                )
            } else current
        }
    }

    fun setInput(text: String) {
        _state.update { it.copy(inputText = text) }
    }
}
