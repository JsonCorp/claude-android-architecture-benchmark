package com.englishai.app.ui.screens.phrases

import androidx.lifecycle.ViewModel
import com.englishai.app.domain.model.Phrase
import com.englishai.app.domain.usecase.GetPhrasesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class PhrasesViewModel @Inject constructor(
    getPhrases: GetPhrasesUseCase,
) : ViewModel() {

    private val _phrases = MutableStateFlow(getPhrases())
    val phrases: StateFlow<List<Phrase>> = _phrases.asStateFlow()

    private val _index = MutableStateFlow(0)
    val index: StateFlow<Int> = _index.asStateFlow()

    private val _revealed = MutableStateFlow(false)
    val revealed: StateFlow<Boolean> = _revealed.asStateFlow()

    fun toggleReveal() {
        _revealed.update { !it }
    }

    fun next() {
        val list = _phrases.value
        _revealed.value = false
        _index.update { (it + 1) % list.size.coerceAtLeast(1) }
    }

    fun toggleSave() {
        val current = _index.value
        _phrases.update { list ->
            list.mapIndexed { i, p -> if (i == current) p.copy(saved = !p.saved) else p }
        }
    }
}
