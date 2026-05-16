package com.englishai.presentation.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.englishai.domain.model.EnglishLevel
import com.englishai.domain.model.GoalType
import com.englishai.domain.model.JobType
import com.englishai.domain.model.LevelTestData
import com.englishai.domain.model.SituationType
import com.englishai.domain.usecase.CompleteOnboardingUseCase
import com.englishai.domain.usecase.SaveGoalUseCase
import com.englishai.domain.usecase.SaveJobUseCase
import com.englishai.domain.usecase.SaveLevelUseCase
import com.englishai.domain.usecase.SaveNameUseCase
import com.englishai.domain.usecase.SaveSituationsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class OnboardingState(
    val name: String = "",
    val goal: GoalType = GoalType.NONE,
    val job: JobType = JobType.NONE,
    val situations: List<SituationType> = emptyList(),
    val testAnswers: Map<Int, String> = emptyMap(),
)

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val saveNameUseCase: SaveNameUseCase,
    private val saveGoalUseCase: SaveGoalUseCase,
    private val saveJobUseCase: SaveJobUseCase,
    private val saveSituationsUseCase: SaveSituationsUseCase,
    private val saveLevelUseCase: SaveLevelUseCase,
    private val completeOnboardingUseCase: CompleteOnboardingUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(OnboardingState())
    val state = _state.asStateFlow()

    fun setName(name: String) {
        _state.update { it.copy(name = name.take(20)) }
    }

    fun setGoal(goal: GoalType) {
        _state.update { it.copy(goal = goal) }
    }

    fun setJob(job: JobType) {
        _state.update { it.copy(job = job) }
    }

    fun toggleSituation(situation: SituationType) {
        _state.update { state ->
            val updated = if (situation in state.situations)
                state.situations - situation
            else
                state.situations + situation
            state.copy(situations = updated)
        }
    }

    fun setTestAnswer(questionIndex: Int, answerId: String) {
        _state.update { it.copy(testAnswers = it.testAnswers + (questionIndex to answerId)) }
    }

    fun saveName() = viewModelScope.launch { saveNameUseCase(state.value.name) }

    fun saveGoal() = viewModelScope.launch { saveGoalUseCase(state.value.goal) }

    fun saveJob() = viewModelScope.launch { saveJobUseCase(state.value.job) }

    fun saveSituations() = viewModelScope.launch { saveSituationsUseCase(state.value.situations) }

    fun finishOnboarding() = viewModelScope.launch {
        saveLevelUseCase(EnglishLevel.B1)
        completeOnboardingUseCase()
    }

    fun getTestScore(): Int {
        val answers = state.value.testAnswers
        return LevelTestData.questions.indices.count { i ->
            answers[i] == LevelTestData.questions[i].correctId
        }
    }
}
