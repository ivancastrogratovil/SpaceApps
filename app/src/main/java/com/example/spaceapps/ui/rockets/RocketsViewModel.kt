package com.example.spaceapps.ui.rockets

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spaceapps.domain.model.Rocket
import com.example.spaceapps.data.repository.RocketRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class RocketsUiState {
    object Loading : RocketsUiState()
    data class Success(val rockets: List<Rocket>) : RocketsUiState()
    object Empty : RocketsUiState()
    data class Error(val message: String) : RocketsUiState()
}

class RocketsViewModel(private val repository: RocketRepository) : ViewModel() {

    private val _state = MutableStateFlow<RocketsUiState>(RocketsUiState.Loading)
    val state: StateFlow<RocketsUiState> = _state

    fun loadRockets() {
        viewModelScope.launch {
            _state.value = RocketsUiState.Loading

            val result = repository.getRockets()
            _state.value = result.fold(
                onSuccess = {
                    if (it.isEmpty()) RocketsUiState.Empty
                    else RocketsUiState.Success(it)
                },
                onFailure = {
                    RocketsUiState.Error("Error al cargar. Verifica tu conexión")
                }
            )
        }
    }
}
