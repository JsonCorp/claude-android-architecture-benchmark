package com.englishai.app.ui.screens.toeic

import androidx.lifecycle.ViewModel
import com.englishai.app.domain.model.ToeicQuestion
import com.englishai.app.domain.usecase.GetToeicQuestionsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

data class ToeicResult(val correct: Boolean, val picked: String)

@HiltViewModel
class ToeicViewModel @Inject constructor(
    getToeicQuestions: GetToeicQuestionsUseCase,
) : ViewModel() {

    val total: Int = 10
    private val pool: List<ToeicQuestion> = getToeicQuestions()

    private val _index = MutableStateFlow(0)
    val index: StateFlow<Int> = _index.asStateFlow()

    private val _picked = MutableStateFlow<String?>(null)
    val picked: StateFlow<String?> = _picked.asStateFlow()

    private val _results = MutableStateFlow<List<ToeicResult>>(emptyList())
    val results: StateFlow<List<ToeicResult>> = _results.asStateFlow()

    private val _done = MutableStateFlow(false)
    val done: StateFlow<Boolean> = _done.asStateFlow()

    fun currentQuestion(): ToeicQuestion = pool[_index.value % pool.size]

    fun pick(id: String) {
        if (_results.value.size > _index.value) return
        _picked.value = id
    }

    fun submit() {
        val pickedId = _picked.value ?: return
        val correct = pickedId == currentQuestion().correctId
        _results.update { it + ToeicResult(correct = correct, picked = pickedId) }
    }

    fun nextOrFinish() {
        if (_index.value + 1 >= total) {
            _done.value = true
        } else {
            _index.update { it + 1 }
            _picked.value = null
        }
    }

    fun restart() {
        _index.value = 0
        _picked.value = null
        _results.value = emptyList()
        _done.value = false
    }
}
