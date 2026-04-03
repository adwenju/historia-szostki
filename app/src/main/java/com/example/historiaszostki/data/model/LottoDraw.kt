package com.example.historiaszostki.data.model

import kotlinx.serialization.Serializable

@Serializable
data class LottoDraw(
    val date: String,
    val drawNumber: Int,
    val numbers: List<Int>,
    val jackpotLabel: String,
    val whatItCouldBuy: String,
    val reflection: String
)
