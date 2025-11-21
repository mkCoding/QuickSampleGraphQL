package com.example.quicksamplegraphql.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quicksamplegraphql.domain.usecase.GetContinentsUseCase
import com.example.quicksamplegraphql.domain.model.Continent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ContinentsViewModel @Inject constructor(
    private val useCase: GetContinentsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ContinentUiState())
    val uiState: StateFlow<ContinentUiState> = _uiState.asStateFlow()  // read-only

    init {
        loadContinents()
    }

    private fun loadContinents() {
        viewModelScope.launch {
            // Update loading state
            _uiState.value = _uiState.value.copy(isLoading = true)

            val result = useCase.invoke()
            result.onSuccess { continents ->
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    continents = continents,
                    error = null
                )
            }

            result.onFailure { exception ->
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = exception.message
                )
            }
        }
    }
}



data class ContinentUiState(
    val isLoading: Boolean = false,
    val continents: List<Continent> = emptyList(),
    val error: String? = null
)