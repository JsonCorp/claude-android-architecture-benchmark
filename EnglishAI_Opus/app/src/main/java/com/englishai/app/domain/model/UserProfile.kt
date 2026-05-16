package com.englishai.app.domain.model

data class UserProfile(
    val name: String = "",
    val goalId: String? = null,
    val jobId: String? = null,
    val situationIds: Set<String> = emptySet(),
    val levelCode: String? = null,
    val onboardingCompleted: Boolean = false,
)
