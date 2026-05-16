package com.englishai.presentation.navigation

sealed class Screen(val route: String) {
    // Onboarding
    data object Welcome : Screen("welcome")
    data object Name : Screen("name")
    data object Goal : Screen("goal")
    data object Job : Screen("job")
    data object Situations : Screen("situations")
    data object TestIntro : Screen("test_intro")
    data object TestQuestion : Screen("test_question/{index}") {
        fun createRoute(index: Int) = "test_question/$index"
    }
    data object Analyzing : Screen("analyzing")
    data object Result : Screen("result")

    // Main
    data object Home : Screen("home")

    // Features
    data object Chat : Screen("chat")
    data object Shadowing : Screen("shadowing")
    data object Diary : Screen("diary")
    data object Phrases : Screen("phrases")
    data object Toeic : Screen("toeic")
}
