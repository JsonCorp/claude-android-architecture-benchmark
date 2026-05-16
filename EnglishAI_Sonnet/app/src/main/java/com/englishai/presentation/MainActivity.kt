package com.englishai.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.rememberNavController
import com.englishai.presentation.home.HomeViewModel
import com.englishai.presentation.navigation.NavGraph
import com.englishai.presentation.navigation.Screen
import com.englishai.presentation.theme.BgColor
import com.englishai.presentation.theme.EnglishAITheme
import dagger.hilt.android.AndroidEntryPoint
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.toArgb
import androidx.core.view.WindowCompat

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        WindowCompat.setDecorFitsSystemWindows(window, false)
        window.statusBarColor = android.graphics.Color.TRANSPARENT
        window.navigationBarColor = android.graphics.Color.TRANSPARENT

        setContent {
            EnglishAITheme {
                AppRoot()
            }
        }
    }
}

@Composable
private fun AppRoot() {
    val navController = rememberNavController()
    val homeViewModel: HomeViewModel = hiltViewModel()
    val profile by homeViewModel.userProfile.collectAsState()

    val startDestination = if (profile.isOnboardingComplete) Screen.Home.route else Screen.Welcome.route

    androidx.compose.foundation.layout.Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BgColor),
    ) {
        NavGraph(navController = navController, startDestination = startDestination)
    }
}
