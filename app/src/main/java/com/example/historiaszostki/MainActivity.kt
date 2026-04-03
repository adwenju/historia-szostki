package com.example.historiaszostki

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.historiaszostki.data.repository.AssetLottoRepository
import com.example.historiaszostki.ui.screen.HistoriaApp
import com.example.historiaszostki.ui.theme.HistoriaSzostkiTheme
import com.example.historiaszostki.ui.viewmodel.HistoryViewModel
import com.example.historiaszostki.ui.viewmodel.HistoryViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            HistoriaSzostkiTheme {
                val vm: HistoryViewModel = viewModel(
                    factory = HistoryViewModelFactory(AssetLottoRepository(applicationContext.assets))
                )
                val uiState by vm.uiState.collectAsState()
                Surface {
                    HistoriaApp(
                        state = uiState,
                        onNumberToggle = vm::toggleNumber,
                        onAnalyze = vm::analyzeHistory,
                        onReset = vm::startOver
                    )
                }
            }
        }
    }
}
