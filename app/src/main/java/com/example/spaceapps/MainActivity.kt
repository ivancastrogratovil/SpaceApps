package com.example.spaceapps

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.spaceapps.navigation.AppNavigation
import com.example.spaceapps.ui.theme.SpaceAppsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SpaceAppsTheme {
                AppNavigation()
            }
        }
    }
}
