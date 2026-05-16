package com.englishai.app.di

import com.englishai.app.data.repository.ChatRepositoryImpl
import com.englishai.app.data.repository.LearningRepositoryImpl
import com.englishai.app.data.repository.UserRepositoryImpl
import com.englishai.app.domain.repository.ChatRepository
import com.englishai.app.domain.repository.LearningRepository
import com.englishai.app.domain.repository.UserRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindUserRepository(impl: UserRepositoryImpl): UserRepository

    @Binds
    @Singleton
    abstract fun bindLearningRepository(impl: LearningRepositoryImpl): LearningRepository

    @Binds
    @Singleton
    abstract fun bindChatRepository(impl: ChatRepositoryImpl): ChatRepository
}
