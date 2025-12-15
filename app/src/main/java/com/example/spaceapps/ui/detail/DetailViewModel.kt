package com.example.spaceapps.ui.detail

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spaceapps.data.repository.RocketRepository
import com.example.spaceapps.domain.model.Rocket
import kotlinx.coroutines.launch

class DetailViewModel(
    private val repository: RocketRepository
) : ViewModel() {

    var rocket by mutableStateOf<Rocket?>(null)
        private set

    fun load(id: String) {
        viewModelScope.launch {
            rocket = repository.getRocket(id)
        }
    }
}
