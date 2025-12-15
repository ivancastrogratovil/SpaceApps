package com.example.spaceapps.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [RocketEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun rocketDao(): RocketDao
}
