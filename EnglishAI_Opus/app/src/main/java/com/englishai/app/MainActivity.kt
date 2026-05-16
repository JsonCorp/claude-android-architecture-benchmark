package com.englishai.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.core.view.WindowCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import androidx.navigation.compose.rememberNavController
import com.englishai.app.domain.model.UserProfile
import com.englishai.app.domain.usecase.ObserveUserProfileUseCase
import com.englishai.app.ui.navigation.AppDestinations
import com.englishai.app.ui.navigation.AppNavGraph
import com.englishai.app.ui.theme.AppColors
import com.englishai.app.ui.theme.EnglishAITheme
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class RootViewModel @Inject constructor(
    observeProfile: ObserveUserProfileUseCase,
) : ViewModel() {
    val profile: StateFlow<UserProfile> = observeProfile()
        .stateIn(viewModelScope, SharingStarted.Eagerly, UserProfile())
}

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: RootViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, true)
        setContent {
            EnglishAITheme {
                val navController = rememberNavController()
                val profile by viewModel.profile.collectAsStateWithLifecycle()
                val startDestination = if (profile.onboardingCompleted) {
                    AppDestinations.HOME
                } else {
                    AppDestinations.WELCOME
                }
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(AppColors.Bg),
                    color = AppColors.Bg,
                ) {
                    AppNavGraph(
                        navController = navController,
                        startDestination = startDestination,
                    )
                }
            }
        }
    }
}
