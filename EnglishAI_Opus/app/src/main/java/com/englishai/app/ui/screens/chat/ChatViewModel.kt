package com.englishai.app.ui.screens.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.englishai.app.domain.model.ChatMessage
import com.englishai.app.domain.usecase.LoadInitialChatUseCase
import com.englishai.app.domain.usecase.ObserveChatUseCase
import com.englishai.app.domain.usecase.SendChatMessageUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    observeChat: ObserveChatUseCase,
    private val loadInitial: LoadInitialChatUseCase,
    private val sendMessage: SendChatMessageUseCase,
) : ViewModel() {

    val messages: StateFlow<List<ChatMessage>> = observeChat()
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    init {
        viewModelScope.launch { loadInitial() }
    }

    fun send(text: String) {
        if (text.isBlank()) return
        viewModelScope.launch { sendMessage(text) }
    }
}
