package com.englishai.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.englishai.domain.model.LevelTestData
import com.englishai.presentation.features.chat.ChatScreen
import com.englishai.presentation.features.diary.DiaryScreen
import com.englishai.presentation.features.phrases.PhrasesScreen
import com.englishai.presentation.features.shadowing.ShadowingScreen
import com.englishai.presentation.features.toeic.ToeicScreen
import com.englishai.presentation.home.HomeScreen
import com.englishai.presentation.onboarding.OnboardingViewModel
import com.englishai.presentation.onboarding.screens.AnalyzingScreen
import com.englishai.presentation.onboarding.screens.GoalScreen
import com.englishai.presentation.onboarding.screens.JobScreen
import com.englishai.presentation.onboarding.screens.NameScreen
import com.englishai.presentation.onboarding.screens.ResultScreen
import com.englishai.presentation.onboarding.screens.SituationsScreen
import com.englishai.presentation.onboarding.screens.TestIntroScreen
import com.englishai.presentation.onboarding.screens.TestQuestionScreen
import com.englishai.presentation.onboarding.screens.WelcomeScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    startDestination: String,
) {
    val onboardingViewModel: OnboardingViewModel = hiltViewModel()
    val state by onboardingViewModel.state.collectAsState()

    NavHost(navController = navController, startDestination = startDestination) {

        composable(Screen.Welcome.route) {
            WelcomeScreen(onStart = { navController.navigate(Screen.Name.route) })
        }

        composable(Screen.Name.route) {
            NameScreen(
                name = state.name,
                onNameChange = onboardingViewModel::setName,
                onNext = {
                    onboardingViewModel.saveName()
                    navController.navigate(Screen.Goal.route)
                },
                onBack = { navController.popBackStack() },
            )
        }

        composable(Screen.Goal.route) {
            GoalScreen(
                selected = state.goal,
                onSelect = onboardingViewModel::setGoal,
                onNext = {
                    onboardingViewModel.saveGoal()
                    navController.navigate(Screen.Job.route)
                },
                onBack = { navController.popBackStack() },
            )
        }

        composable(Screen.Job.route) {
            JobScreen(
                selected = state.job,
                onSelect = onboardingViewModel::setJob,
                onNext = {
                    onboardingViewModel.saveJob()
                    navController.navigate(Screen.Situations.route)
                },
                onBack = { navController.popBackStack() },
            )
        }

        composable(Screen.Situations.route) {
            SituationsScreen(
                selected = state.situations,
                onToggle = onboardingViewModel::toggleSituation,
                onNext = {
                    onboardingViewModel.saveSituations()
                    navController.navigate(Screen.TestIntro.route)
                },
                onBack = { navController.popBackStack() },
            )
        }

        composable(Screen.TestIntro.route) {
            TestIntroScreen(
                onNext = { navController.navigate(Screen.TestQuestion.createRoute(0)) },
                onBack = { navController.popBackStack() },
            )
        }

        composable(
            route = Screen.TestQuestion.route,
            arguments = listOf(navArgument("index") { type = NavType.IntType }),
        ) { backStackEntry ->
            val index = backStackEntry.arguments?.getInt("index") ?: 0
            val isLast = index == LevelTestData.questions.size - 1
            TestQuestionScreen(
                questionIndex = index,
                selectedAnswer = state.testAnswers[index],
                onAnswer = { onboardingViewModel.setTestAnswer(index, it) },
                onNext = {
                    if (isLast) navController.navigate(Screen.Analyzing.route)
                    else navController.navigate(Screen.TestQuestion.createRoute(index + 1))
                },
                onBack = { navController.popBackStack() },
            )
        }

        composable(Screen.Analyzing.route) {
            AnalyzingScreen(
                onDone = {
                    navController.navigate(Screen.Result.route) {
                        popUpTo(Screen.Analyzing.route) { inclusive = true }
                    }
                },
            )
        }

        composable(Screen.Result.route) {
            ResultScreen(
                name = state.name,
                onFinish = {
                    onboardingViewModel.finishOnboarding()
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Welcome.route) { inclusive = true }
                    }
                },
            )
        }

        composable(Screen.Home.route) {
            HomeScreen(
                onOpenFeature = { key ->
                    when (key) {
                        "chat" -> navController.navigate(Screen.Chat.route)
                        "shadow" -> navController.navigate(Screen.Shadowing.route)
                        "toeic" -> navController.navigate(Screen.Toeic.route)
                        "diary" -> navController.navigate(Screen.Diary.route)
                        "phrases" -> navController.navigate(Screen.Phrases.route)
                    }
                },
                onRestart = {
                    navController.navigate(Screen.Welcome.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                },
            )
        }

        composable(Screen.Chat.route) {
            ChatScreen(onBack = { navController.popBackStack() })
        }

        composable(Screen.Shadowing.route) {
            ShadowingScreen(onBack = { navController.popBackStack() })
        }

        composable(Screen.Diary.route) {
            DiaryScreen(onBack = { navController.popBackStack() })
        }

        composable(Screen.Phrases.route) {
            PhrasesScreen(onBack = { navController.popBackStack() })
        }

        composable(Screen.Toeic.route) {
            ToeicScreen(onBack = { navController.popBackStack() })
        }
    }
}
