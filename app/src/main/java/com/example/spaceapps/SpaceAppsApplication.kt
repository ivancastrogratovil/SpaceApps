package com.example.spaceapps

import android.app.Application
import com.example.spaceapps.di.AppContainer
import com.example.spaceapps.di.DefaultAppContainer

class SpaceAppsApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer(this)
    }
}
