package com.example.spaceapps.di

import android.content.Context
import androidx.room.Room
import com.example.spaceapps.data.local.AppDatabase
import com.example.spaceapps.data.repository.RocketRepository

interface AppContainer {
    val rocketRepository: RocketRepository
}

class DefaultAppContainer(private val context: Context) : AppContainer {

    private val db: AppDatabase by lazy {
        Room.databaseBuilder(
            context.applicationContext,
            AppDatabase::class.java,
            "spaceapps.db"
        ).build()
    }

    override val rocketRepository: RocketRepository by lazy {
        RocketRepository(db.rocketDao())
    }
}
