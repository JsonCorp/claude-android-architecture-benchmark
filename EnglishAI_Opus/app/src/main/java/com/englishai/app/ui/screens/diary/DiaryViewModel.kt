package com.englishai.app.ui.screens.diary

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.englishai.app.domain.model.DiaryAnalysis
import com.englishai.app.domain.usecase.AnalyzeDiaryUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DiaryViewModel @Inject constructor(
    private val analyze: AnalyzeDiaryUseCase,
) : ViewModel() {

    private val seed = "Today I had a long meeting with the design team. We discuss about new onboarding flow for almost two hours. I felt little tired but it was productive."

    private val _text = MutableStateFlow(seed)
    val text: StateFlow<String> = _text.asStateFlow()

    private val _analysis = MutableStateFlow<DiaryAnalysis?>(null)
    val analysis: StateFlow<DiaryAnalysis?> = _analysis.asStateFlow()

    init {
        runAnalysis()
    }

    fun onTextChange(value: String) {
        _text.value = value
    }

    fun runAnalysis() {
        viewModelScope.launch {
            _analysis.value = analyze(_text.value)
        }
    }
}
