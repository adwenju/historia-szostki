package com.example.historiaszostki.data.repository

import android.content.res.AssetManager
import com.example.historiaszostki.data.model.LottoDraw
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.decodeFromStream

class AssetLottoRepository(
    private val assetManager: AssetManager,
    private val json: Json = Json { ignoreUnknownKeys = true }
) : LottoRepository {

    override suspend fun loadDraws(): Result<List<LottoDraw>> = runCatching {
        assetManager.open(FILE_NAME).use { stream ->
            json.decodeFromStream<List<LottoDraw>>(stream)
        }.filter { it.numbers.size == REQUIRED_NUMBERS }
    }.mapCatching { draws ->
        require(draws.isNotEmpty()) { "Brak danych losowań w pliku assets." }
        draws
    }

    private companion object {
        private const val FILE_NAME = "lotto_draws.json"
        private const val REQUIRED_NUMBERS = 6
    }
}
