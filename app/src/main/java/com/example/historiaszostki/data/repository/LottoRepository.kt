package com.example.historiaszostki.data.repository

import com.example.historiaszostki.data.model.LottoDraw

interface LottoRepository {
    suspend fun loadDraws(): Result<List<LottoDraw>>
}
