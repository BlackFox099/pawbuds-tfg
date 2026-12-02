package com.example.pawbuds.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.pawbuds.data.local.converter.Converters
import com.example.pawbuds.data.local.dao.ChatDao
import com.example.pawbuds.data.local.dao.ProfileDao
import com.example.pawbuds.data.local.entity.DogEntity
import com.example.pawbuds.data.local.entity.MatchEntity
import com.example.pawbuds.data.local.entity.MessageEntity
import com.example.pawbuds.data.local.entity.ProfileEntity

@Database(
    entities = [
        ProfileEntity::class,
        DogEntity::class,
        MatchEntity::class,
        MessageEntity::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class PawBudsDatabase : RoomDatabase() {
    abstract fun profileDao(): ProfileDao
    abstract fun chatDao(): ChatDao
}