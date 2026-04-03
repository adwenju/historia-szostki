package com.example.historiaszostki.ui.state

import com.example.historiaszostki.domain.AnalysisResult

sealed interface AppUiState {
    data object LoadingData : AppUiState
    data class DataError(val message: String) : AppUiState
    data class NumberSelection(val selectedNumbers: Set<Int>) : AppUiState
    data class Searching(val selectedNumbers: Set<Int>) : AppUiState
    data class Result(
        val selectedNumbers: Set<Int>,
        val analysisResult: AnalysisResult
    ) : AppUiState
}
