package com.englishai.app.ui.screens.leveltest

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.englishai.app.domain.model.LevelResult
import com.englishai.app.domain.model.TestQuestion
import com.englishai.app.domain.usecase.CompleteOnboardingUseCase
import com.englishai.app.domain.usecase.EvaluateLevelUseCase
import com.englishai.app.domain.usecase.GetTestQuestionsUseCase
import com.englishai.app.domain.usecase.ObserveUserProfileUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LevelTestViewModel @Inject constructor(
    getTestQuestions: GetTestQuestionsUseCase,
    private val evaluateLevel: EvaluateLevelUseCase,
    private val completeOnboarding: CompleteOnboardingUseCase,
    observeProfile: ObserveUserProfileUseCase,
) : ViewModel() {

    val questions: List<TestQuestion> = getTestQuestions()
    val profile = observeProfile().stateIn(
        viewModelScope, SharingStarted.Eagerly,
        com.englishai.app.domain.model.UserProfile(),
    )

    private val _answers = MutableStateFlow<List<String?>>(List(questions.size) { null })
    val answers: StateFlow<List<String?>> = _answers.asStateFlow()

    private val _result = MutableStateFlow<LevelResult?>(null)
    val result: StateFlow<LevelResult?> = _result.asStateFlow()

    fun setAnswer(index: Int, optionId: String) {
        _answers.update { list ->
            list.toMutableList().also { it[index] = optionId }
        }
    }

    fun evaluate() {
        viewModelScope.launch {
            _result.value = evaluateLevel(_answers.value, profile.value.name)
        }
    }

    fun finishOnboarding() {
        viewModelScope.launch { completeOnboarding() }
    }
}
