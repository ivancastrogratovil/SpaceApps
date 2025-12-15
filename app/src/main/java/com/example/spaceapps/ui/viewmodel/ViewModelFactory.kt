package com.example.spaceapps.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.spaceapps.di.AppContainer
import com.example.spaceapps.ui.detail.DetailViewModel
import com.example.spaceapps.ui.rockets.RocketsViewModel

class ViewModelFactory(private val container: AppContainer) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(DetailViewModel::class.java) -> {
                @Suppress("UNCHECKED_CAST")
                DetailViewModel(container.rocketRepository) as T
            }
            modelClass.isAssignableFrom(RocketsViewModel::class.java) -> {
                @Suppress("UNCHECKED_CAST")
                RocketsViewModel(container.rocketRepository) as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
