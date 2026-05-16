package com.englishai.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.englishai.domain.model.UserProfile
import com.englishai.domain.usecase.GetUserProfileUseCase
import com.englishai.domain.usecase.ResetOnboardingUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getUserProfile: GetUserProfileUseCase,
    private val resetOnboarding: ResetOnboardingUseCase,
) : ViewModel() {

    val userProfile = getUserProfile()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), UserProfile())

    fun resetOnboarding() = viewModelScope.launch { resetOnboarding.invoke() }
}
