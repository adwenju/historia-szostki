package com.example.historiaszostki.ui.screen

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.historiaszostki.data.model.LottoDraw
import com.example.historiaszostki.domain.AnalysisResult
import com.example.historiaszostki.ui.state.AppUiState
import com.example.historiaszostki.ui.theme.DeepNavy
import com.example.historiaszostki.ui.theme.HistoriaSzostkiTheme

@Composable
fun HistoriaApp(
    state: AppUiState,
    onNumberToggle: (Int) -> Unit,
    onAnalyze: () -> Unit,
    onReset: () -> Unit
) {
    Surface(modifier = Modifier.fillMaxSize()) {
        when (state) {
            is AppUiState.LoadingData -> CenterMessage("Ładowanie historii...")
            is AppUiState.DataError -> ErrorScreen(state.message, onReset)
            is AppUiState.NumberSelection -> NumberSelectionScreen(
                selectedNumbers = state.selectedNumbers,
                onToggle = onNumberToggle,
                onAnalyze = onAnalyze
            )

            is AppUiState.Searching -> SearchingScreen()
            is AppUiState.Result -> ResultScreen(state.analysisResult, onReset)
        }
    }
}

@Composable
private fun NumberSelectionScreen(
    selectedNumbers: Set<Int>,
    onToggle: (Int) -> Unit,
    onAnalyze: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Historia Szóstki", style = MaterialTheme.typography.headlineLarge)
        Spacer(Modifier.height(8.dp))
        Text(
            "Wybierz 6 liczb i sprawdź, czy Twoja historia kiedyś się wydarzyła.",
            style = MaterialTheme.typography.bodyLarge
        )
        Spacer(Modifier.height(16.dp))
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier.weight(1f)
        ) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(7),
                contentPadding = PaddingValues(12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items((1..49).toList()) { number ->
                    NumberBall(
                        number = number,
                        selected = number in selectedNumbers,
                        onClick = { onToggle(number) }
                    )
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        SelectedNumbersSection(selectedNumbers)
        Spacer(Modifier.height(12.dp))
        Button(
            onClick = onAnalyze,
            enabled = selectedNumbers.size == 6,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Sprawdź historię")
        }
    }
}

@Composable
private fun NumberBall(number: Int, selected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(42.dp)
            .shadow(6.dp, CircleShape)
            .background(
                color = if (selected) MaterialTheme.colorScheme.primary else DeepNavy,
                shape = CircleShape
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = number.toString(),
            color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun SelectedNumbersSection(selectedNumbers: Set<Int>) {
    Card(shape = RoundedCornerShape(18.dp)) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text("Wybrane liczby", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(6.dp))
            val text = if (selectedNumbers.isEmpty()) "Brak" else selectedNumbers.sorted().joinToString(", ")
            Text(text, style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Composable
private fun SearchingScreen() {
    val transition = rememberInfiniteTransition(label = "planet")
    val rotation = transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 900, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "rotation"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(120.dp)
                .rotate(rotation.value)
                .background(
                    brush = Brush.sweepGradient(
                        listOf(
                            MaterialTheme.colorScheme.primary,
                            MaterialTheme.colorScheme.secondary,
                            MaterialTheme.colorScheme.primary
                        )
                    ),
                    shape = CircleShape
                )
        )
        Spacer(Modifier.height(24.dp))
        Text("Przeszukuję historię losowań…", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(8.dp))
        Text(
            "Twoje liczby podróżują przez czas.",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun ResultScreen(result: AnalysisResult, onReset: () -> Unit) {
    val sixHit = result.exactSixHit
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier.weight(1f)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                if (sixHit != null) {
                    SuccessResultContent(sixHit)
                } else {
                    FailureResultContent(result)
                }
            }
        }
        Spacer(Modifier.height(14.dp))
        Button(onClick = onReset, modifier = Modifier.fillMaxWidth()) {
            Text("Wybierz nowe liczby")
        }
    }
}

@Composable
private fun SuccessResultContent(hit: LottoDraw) {
    Text("Trafiłeś szóstkę", style = MaterialTheme.typography.headlineMedium)
    Spacer(Modifier.height(8.dp))
    Text("Data losowania: ${hit.date}")
    Text("Numer losowania: ${hit.drawNumber}")
    Spacer(Modifier.height(14.dp))
    SectionCard(
        title = "Tamta wygrana",
        body = "Gdybyś zagrał tym kuponem wtedy, Twoje liczby dałyby pełną wygraną: ${hit.jackpotLabel}."
    )
    SectionCard(title = "Na co mogła wystarczyć", body = hit.whatItCouldBuy)
    SectionCard(title = "Co zostaje", body = hit.reflection)
    Spacer(Modifier.height(10.dp))
    Text(
        "Szczęście nie zależy od wygranej. Ono już jest przy Tobie.",
        style = MaterialTheme.typography.bodyLarge
    )
}

@Composable
private fun FailureResultContent(result: AnalysisResult) {
    Text("Twoja szóstka nie padła w tym okresie.", style = MaterialTheme.typography.headlineMedium)
    Spacer(Modifier.height(8.dp))
    Text("Ale Twoja historia wciąż trwa.", style = MaterialTheme.typography.bodyLarge)
    Spacer(Modifier.height(14.dp))
    Text("Najbliżej było: ${result.bestHitCount}/6")
    result.closestDraw?.let {
        Text("Najbliższe losowanie: ${it.date}")
    }
    Spacer(Modifier.height(16.dp))
    Text(
        "Nie każda liczba musi się zgodzić, żeby coś ważnego już było po Twojej stronie.",
        style = MaterialTheme.typography.bodyLarge
    )
}

@Composable
private fun SectionCard(title: String, body: String) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.background),
        modifier = Modifier
            .padding(vertical = 6.dp)
            .fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(4.dp))
            Text(body, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
private fun ErrorScreen(message: String, onRetry: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Nie udało się otworzyć kroniki", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(10.dp))
        Text(message, textAlign = TextAlign.Center)
        Spacer(Modifier.height(16.dp))
        Button(onClick = onRetry) {
            Text("Spróbuj ponownie")
        }
    }
}

@Composable
private fun CenterMessage(text: String) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CircularProgressIndicator()
        Spacer(Modifier.height(12.dp))
        Text(text)
    }
}

@Preview(showBackground = true)
@Composable
private fun SelectionPreview() {
    HistoriaSzostkiTheme {
        NumberSelectionScreen(selectedNumbers = setOf(1, 4, 9), onToggle = {}, onAnalyze = {})
    }
}

@Preview(showBackground = true)
@Composable
private fun ResultPreview() {
    HistoriaSzostkiTheme {
        ResultScreen(
            result = AnalysisResult(
                exactSixHit = LottoDraw(
                    date = "2022-01-25",
                    drawNumber = 6679,
                    numbers = listOf(1, 6, 8, 35, 38, 49),
                    jackpotLabel = "2,3 mln zł",
                    whatItCouldBuy = "solidny samochód klasy średniej i duży zapas spokoju",
                    reflection = "Nie każda wielka zmiana zaczyna się od wygranej."
                ),
                bestHitCount = 6,
                closestDraw = null
            ),
            onReset = {}
        )
    }
}
