package com.example.historiaszostki.domain

import com.example.historiaszostki.data.model.LottoDraw
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

class HistoryAnalyzerTest {

    @Test
    fun `returns earliest six hit`() {
        val draws = listOf(
            LottoDraw("2024-01-01", 1, listOf(1, 2, 3, 4, 5, 6), "x", "y", "z"),
            LottoDraw("2022-01-01", 2, listOf(1, 2, 3, 4, 5, 6), "x", "y", "z")
        )

        val result = HistoryAnalyzer.analyze(setOf(1, 2, 3, 4, 5, 6), draws)

        assertNotNull(result.exactSixHit)
        assertEquals("2022-01-01", result.exactSixHit?.date)
        assertEquals(6, result.bestHitCount)
    }

    @Test
    fun `returns best partial hit when no six`() {
        val draws = listOf(
            LottoDraw("2024-01-01", 1, listOf(1, 2, 3, 10, 11, 12), "x", "y", "z"),
            LottoDraw("2024-01-02", 2, listOf(1, 2, 3, 4, 11, 12), "x", "y", "z")
        )

        val result = HistoryAnalyzer.analyze(setOf(1, 2, 3, 4, 5, 6), draws)

        assertEquals(null, result.exactSixHit)
        assertEquals(4, result.bestHitCount)
        assertEquals("2024-01-02", result.closestDraw?.date)
    }
}
