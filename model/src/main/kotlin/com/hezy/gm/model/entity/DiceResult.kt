package com.hezy.gm.model.entity

data class DiceResult(
    val diceType: DiceType,
    val count: Int,
    val results: List<Int>,
    val total: Int,
    val timestamp: Long = System.currentTimeMillis()
)
