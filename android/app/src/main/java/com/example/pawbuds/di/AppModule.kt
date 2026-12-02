package com.example.pawbuds.di

import com.example.pawbuds.data.local.dao.ChatDao
import com.example.pawbuds.data.local.dao.ProfileDao
import com.example.pawbuds.data.repository.ChatRepositoryImpl
import com.example.pawbuds.data.repository.ProfileRepositoryImpl
import com.example.pawbuds.data.repository.SwipeRepositoryImpl
import com.example.pawbuds.domain.model.Dog
import com.example.pawbuds.domain.model.Profile
import com.example.pawbuds.domain.repositories.ChatRepository
import com.example.pawbuds.domain.repositories.ProfileRepository
import com.example.pawbuds.domain.repositories.SwipeRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideProfileRepository(profileDao: ProfileDao): ProfileRepository = ProfileRepositoryImpl(profileDao)

    @Provides
    @Singleton
    fun provideSwipeRepository(chatDao: ChatDao): SwipeRepository = SwipeRepositoryImpl(chatDao)

    @Provides
    @Singleton
    fun provideChatRepository(chatDao: ChatDao): ChatRepository = ChatRepositoryImpl(chatDao)

}