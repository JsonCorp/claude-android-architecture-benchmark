package com.englishai.app.ui.screens.shadowing

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.englishai.app.domain.model.ShadowingScore
import com.englishai.app.domain.model.ShadowingSentence
import com.englishai.app.domain.usecase.GetShadowingSentenceUseCase
import com.englishai.app.domain.usecase.ScoreShadowingUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ShadowingViewModel @Inject constructor(
    getSentence: GetShadowingSentenceUseCase,
    private val scoreShadowing: ScoreShadowingUseCase,
) : ViewModel() {

    private val _index = MutableStateFlow(0)
    val index: StateFlow<Int> = _index.asStateFlow()

    val sentence: StateFlow<ShadowingSentence> = MutableStateFlow(getSentence(0))

    private val _recording = MutableStateFlow(false)
    val recording: StateFlow<Boolean> = _recording.asStateFlow()

    private val _score = MutableStateFlow<ShadowingScore?>(null)
    val score: StateFlow<ShadowingScore?> = _score.asStateFlow()

    fun toggleRecording() {
        val wasRecording = _recording.value
        _recording.value = !wasRecording
        if (wasRecording) {
            viewModelScope.launch {
                _score.value = scoreShadowing(_index.value)
            }
        }
    }

    fun retry() {
        _score.value = null
    }
}
