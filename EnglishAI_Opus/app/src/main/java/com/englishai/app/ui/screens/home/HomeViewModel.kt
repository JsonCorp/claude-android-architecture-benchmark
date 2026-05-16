package com.englishai.app.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.englishai.app.domain.model.HomeFeature
import com.englishai.app.domain.model.UserProfile
import com.englishai.app.domain.usecase.ObserveUserProfileUseCase
import com.englishai.app.domain.usecase.ResetOnboardingUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    observeProfile: ObserveUserProfileUseCase,
    private val resetOnboarding: ResetOnboardingUseCase,
) : ViewModel() {

    val profile: StateFlow<UserProfile> = observeProfile()
        .stateIn(viewModelScope, SharingStarted.Eagerly, UserProfile())

    val features: List<HomeFeature> = HomeFeature.entries

    fun restartOnboarding(onDone: () -> Unit) {
        viewModelScope.launch {
            resetOnboarding()
            onDone()
        }
    }
}
