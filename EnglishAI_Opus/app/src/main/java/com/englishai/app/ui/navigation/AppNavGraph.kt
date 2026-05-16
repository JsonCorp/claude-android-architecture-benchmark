package com.englishai.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.englishai.app.domain.model.HomeFeature
import com.englishai.app.domain.model.LevelResult
import com.englishai.app.domain.model.UserProfile
import com.englishai.app.ui.screens.chat.ChatScreen
import com.englishai.app.ui.screens.diary.DiaryScreen
import com.englishai.app.ui.screens.home.HomeScreen
import com.englishai.app.ui.screens.leveltest.AnalyzingScreen
import com.englishai.app.ui.screens.leveltest.LevelTestViewModel
import com.englishai.app.ui.screens.leveltest.ResultScreen
import com.englishai.app.ui.screens.leveltest.TestIntroScreen
import com.englishai.app.ui.screens.leveltest.TestQuestionScreen
import com.englishai.app.ui.screens.onboarding.GoalScreen
import com.englishai.app.ui.screens.onboarding.JobScreen
import com.englishai.app.ui.screens.onboarding.NameScreen
import com.englishai.app.ui.screens.onboarding.OnboardingViewModel
import com.englishai.app.ui.screens.onboarding.SituationsScreen
import com.englishai.app.ui.screens.phrases.PhrasesScreen
import com.englishai.app.ui.screens.shadowing.ShadowingScreen
import com.englishai.app.ui.screens.toeic.ToeicScreen
import com.englishai.app.ui.screens.welcome.WelcomeScreen

@Composable
fun AppNavGraph(navController: NavHostController, startDestination: String) {
    NavHost(navController = navController, startDestination = startDestination) {
        welcomeFlow(navController)
        onboardingFlow(navController)
        levelTestFlow(navController)
        homeFlow(navController)
    }
}

private fun NavGraphBuilder.welcomeFlow(navController: NavHostController) {
    composable(AppDestinations.WELCOME) {
        WelcomeScreen(onStart = { navController.navigate(AppDestinations.ONBOARDING_NAME) })
    }
}

private fun NavGraphBuilder.onboardingFlow(navController: NavHostController) {
    composable(AppDestinations.ONBOARDING_NAME) {
        val vm: OnboardingViewModel = hiltViewModel()
        val profile: UserProfile by vm.profile.collectAsStateWithLifecycle()
        NameScreen(
            initialName = profile.name,
            onNext = {
                vm.onNameChanged(it)
                navController.navigate(AppDestinations.ONBOARDING_GOAL)
            },
            onBack = { navController.popBackStack() },
        )
    }
    composable(AppDestinations.ONBOARDING_GOAL) {
        val vm: OnboardingViewModel = hiltViewModel()
        val profile: UserProfile by vm.profile.collectAsStateWithLifecycle()
        GoalScreen(
            initialGoalId = profile.goalId,
            onNext = {
                vm.onGoalSelected(it)
                navController.navigate(AppDestinations.ONBOARDING_JOB)
            },
            onBack = { navController.popBackStack() },
        )
    }
    composable(AppDestinations.ONBOARDING_JOB) {
        val vm: OnboardingViewModel = hiltViewModel()
        val profile: UserProfile by vm.profile.collectAsStateWithLifecycle()
        JobScreen(
            initialJobId = profile.jobId,
            onNext = {
                vm.onJobSelected(it)
                navController.navigate(AppDestinations.ONBOARDING_SITUATIONS)
            },
            onBack = { navController.popBackStack() },
        )
    }
    composable(AppDestinations.ONBOARDING_SITUATIONS) {
        val vm: OnboardingViewModel = hiltViewModel()
        val profile: UserProfile by vm.profile.collectAsStateWithLifecycle()
        SituationsScreen(
            initial = profile.situationIds,
            onNext = {
                vm.onSituationsChanged(it)
                navController.navigate(AppDestinations.TEST_INTRO)
            },
            onBack = { navController.popBackStack() },
        )
    }
}

private fun NavGraphBuilder.levelTestFlow(navController: NavHostController) {
    composable(AppDestinations.TEST_INTRO) {
        TestIntroScreen(
            onStart = { navController.navigate(AppDestinations.TEST_Q1) },
            onBack = { navController.popBackStack() },
        )
    }
    composable(AppDestinations.TEST_Q1) {
        QuestionStep(navController, questionIndex = 0, next = AppDestinations.TEST_Q2)
    }
    composable(AppDestinations.TEST_Q2) {
        QuestionStep(navController, questionIndex = 1, next = AppDestinations.TEST_Q3)
    }
    composable(AppDestinations.TEST_Q3) {
        QuestionStep(navController, questionIndex = 2, next = AppDestinations.TEST_ANALYZING)
    }
    composable(AppDestinations.TEST_ANALYZING) {
        val vm: LevelTestViewModel = hiltViewModel(navController.getBackStackEntry(AppDestinations.TEST_Q1))
        androidx.compose.runtime.LaunchedEffect(Unit) { vm.evaluate() }
        AnalyzingScreen(onDone = {
            navController.navigate(AppDestinations.TEST_RESULT)
        })
    }
    composable(AppDestinations.TEST_RESULT) {
        val vm: LevelTestViewModel = hiltViewModel(navController.getBackStackEntry(AppDestinations.TEST_Q1))
        val profile: UserProfile by vm.profile.collectAsStateWithLifecycle()
        val result: LevelResult? by vm.result.collectAsStateWithLifecycle()
        result?.let {
            ResultScreen(
                result = it,
                name = profile.name,
                onContinue = {
                    vm.finishOnboarding()
                    navController.navigate(AppDestinations.HOME) {
                        popUpTo(AppDestinations.WELCOME) { inclusive = true }
                    }
                },
            )
        }
    }
}

@Composable
private fun QuestionStep(
    navController: NavHostController,
    questionIndex: Int,
    next: String,
) {
    val vm: LevelTestViewModel = hiltViewModel(navController.getBackStackEntry(AppDestinations.TEST_Q1))
    val answers by vm.answers.collectAsStateWithLifecycle()
    val q = vm.questions[questionIndex]
    TestQuestionScreen(
        question = q,
        questionIndex = questionIndex,
        totalQuestions = vm.questions.size,
        selectedId = answers[questionIndex],
        onSelect = { vm.setAnswer(questionIndex, it) },
        onNext = { navController.navigate(next) },
        onBack = { navController.popBackStack() },
        isLast = questionIndex == vm.questions.size - 1,
    )
}

private fun NavGraphBuilder.homeFlow(navController: NavHostController) {
    composable(AppDestinations.HOME) {
        HomeScreen(
            onOpenFeature = { feature ->
                val route = when (feature) {
                    HomeFeature.CHAT -> AppDestinations.CHAT
                    HomeFeature.SHADOWING -> AppDestinations.SHADOWING
                    HomeFeature.DIARY -> AppDestinations.DIARY
                    HomeFeature.PHRASES -> AppDestinations.PHRASES
                    HomeFeature.TOEIC -> AppDestinations.TOEIC
                }
                navController.navigate(route)
            },
            onRestartOnboarding = {
                navController.navigate(AppDestinations.WELCOME) {
                    popUpTo(AppDestinations.HOME) { inclusive = true }
                }
            },
        )
    }
    composable(AppDestinations.CHAT) { ChatScreen(onBack = { navController.popBackStack() }) }
    composable(AppDestinations.SHADOWING) { ShadowingScreen(onBack = { navController.popBackStack() }) }
    composable(AppDestinations.DIARY) { DiaryScreen(onBack = { navController.popBackStack() }) }
    composable(AppDestinations.PHRASES) { PhrasesScreen(onBack = { navController.popBackStack() }) }
    composable(AppDestinations.TOEIC) { ToeicScreen(onBack = { navController.popBackStack() }) }
}
