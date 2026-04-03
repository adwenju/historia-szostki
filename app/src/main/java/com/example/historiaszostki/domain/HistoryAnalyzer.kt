package com.example.historiaszostki.domain

import com.example.historiaszostki.data.model.LottoDraw

data class AnalysisResult(
    val exactSixHit: LottoDraw?,
    val bestHitCount: Int,
    val closestDraw: LottoDraw?
)

object HistoryAnalyzer {
    fun analyze(userNumbers: Set<Int>, draws: List<LottoDraw>): AnalysisResult {
        val sortedDraws = draws.sortedBy { it.date }
        val withMatches = sortedDraws.map { draw ->
            draw to draw.numbers.count { it in userNumbers }
        }

        // Jeśli pełnych trafień jest wiele, wybieramy najwcześniejsze po dacie.
        val sixHit = withMatches.firstOrNull { it.second == 6 }?.first

        val closest = withMatches.maxWithOrNull(
            compareBy<Pair<LottoDraw, Int>> { it.second }
                .thenByDescending { it.first.date }
        )

        return AnalysisResult(
            exactSixHit = sixHit,
            bestHitCount = closest?.second ?: 0,
            closestDraw = closest?.first
        )
    }
}
