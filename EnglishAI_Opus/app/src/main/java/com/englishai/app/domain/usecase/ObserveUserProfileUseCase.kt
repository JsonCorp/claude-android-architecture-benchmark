package com.englishai.app.domain.usecase

import com.englishai.app.domain.model.UserProfile
import com.englishai.app.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveUserProfileUseCase @Inject constructor(
    private val repo: UserRepository,
) {
    operator fun invoke(): Flow<UserProfile> = repo.profile
}
