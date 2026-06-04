package com.hezy.gm.model.gateway

import com.hezy.gm.model.entity.DiceResult
import com.hezy.gm.model.entity.DiceType

interface DiceGateway {
    suspend fun rollDice(diceType: DiceType, count: Int): Result<DiceResult>
    suspend fun rollWithModifier(diceType: DiceType, count: Int, modifier: Int): Result<DiceResult>
}
