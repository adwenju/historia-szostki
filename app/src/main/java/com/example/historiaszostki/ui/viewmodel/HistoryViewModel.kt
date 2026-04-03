package com.example.historiaszostki.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.historiaszostki.data.model.LottoDraw
import com.example.historiaszostki.data.repository.LottoRepository
import com.example.historiaszostki.domain.HistoryAnalyzer
import com.example.historiaszostki.ui.state.AppUiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HistoryViewModel(
    private val repository: LottoRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<AppUiState>(AppUiState.LoadingData)
    val uiState: StateFlow<AppUiState> = _uiState.asStateFlow()

    private var draws: List<LottoDraw> = emptyList()

    init {
        loadHistory()
    }

    fun toggleNumber(number: Int) {
        val state = _uiState.value
        if (state !is AppUiState.NumberSelection) return

        val selected = state.selectedNumbers.toMutableSet()
        when {
            selected.contains(number) -> selected.remove(number)
            selected.size < 6 -> selected.add(number)
        }
        _uiState.value = AppUiState.NumberSelection(selected.toSet())
    }

    fun analyzeHistory() {
        val state = _uiState.value
        if (state !is AppUiState.NumberSelection || state.selectedNumbers.size != 6) return

        val numbers = state.selectedNumbers
        viewModelScope.launch {
            _uiState.value = AppUiState.Searching(numbers)
            delay(2300)
            _uiState.value = AppUiState.Result(
                selectedNumbers = numbers,
                analysisResult = HistoryAnalyzer.analyze(numbers, draws)
            )
        }
    }

    fun startOver() {
        if (draws.isNotEmpty()) {
            _uiState.value = AppUiState.NumberSelection(emptySet())
        } else {
            loadHistory()
        }
    }

    private fun loadHistory() {
        viewModelScope.launch {
            _uiState.value = AppUiState.LoadingData
            repository.loadDraws()
                .onSuccess {
                    draws = it
                    _uiState.value = AppUiState.NumberSelection(emptySet())
                }
                .onFailure {
                    _uiState.value = AppUiState.DataError(
                        message = "Nie mogę odczytać historii losowań. Sprawdź plik danych i spróbuj ponownie."
                    )
                }
        }
    }
}

class HistoryViewModelFactory(
    private val repository: LottoRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return HistoryViewModel(repository) as T
    }
}
