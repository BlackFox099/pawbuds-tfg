package com.example.pawbuds.di

import android.content.Context
import androidx.room.Room
import com.example.pawbuds.data.local.PawBudsDatabase
import com.example.pawbuds.data.local.dao.ChatDao
import com.example.pawbuds.data.local.dao.ProfileDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): PawBudsDatabase {
        return Room.databaseBuilder(
            context,
            PawBudsDatabase::class.java,
            "pawbuds_database"
        ).fallbackToDestructiveMigration().build()
    }

    @Provides
    fun provideProfileDao(database: PawBudsDatabase): ProfileDao = database.profileDao()

    @Provides
    fun provideChatDao(database: PawBudsDatabase): ChatDao = database.chatDao()
}