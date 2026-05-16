package com.englishai.domain.usecase

import com.englishai.domain.model.UserProfile
import com.englishai.domain.repository.UserPreferencesRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUserProfileUseCase @Inject constructor(
    private val repository: UserPreferencesRepository,
) {
    operator fun invoke(): Flow<UserProfile> = repository.getUserProfile()
}
