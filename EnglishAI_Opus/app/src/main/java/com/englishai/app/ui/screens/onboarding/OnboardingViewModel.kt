package com.englishai.app.ui.screens.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.englishai.app.domain.model.UserProfile
import com.englishai.app.domain.usecase.ObserveUserProfileUseCase
import com.englishai.app.domain.usecase.SaveGoalUseCase
import com.englishai.app.domain.usecase.SaveJobUseCase
import com.englishai.app.domain.usecase.SaveNameUseCase
import com.englishai.app.domain.usecase.SaveSituationsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    observeProfile: ObserveUserProfileUseCase,
    private val saveName: SaveNameUseCase,
    private val saveGoal: SaveGoalUseCase,
    private val saveJob: SaveJobUseCase,
    private val saveSituations: SaveSituationsUseCase,
) : ViewModel() {

    val profile: StateFlow<UserProfile> = observeProfile()
        .stateIn(viewModelScope, SharingStarted.Eagerly, UserProfile())

    fun onNameChanged(name: String) {
        viewModelScope.launch { saveName(name) }
    }

    fun onGoalSelected(goalId: String) {
        viewModelScope.launch { saveGoal(goalId) }
    }

    fun onJobSelected(jobId: String) {
        viewModelScope.launch { saveJob(jobId) }
    }

    fun onSituationsChanged(ids: Set<String>) {
        viewModelScope.launch { saveSituations(ids) }
    }
}
