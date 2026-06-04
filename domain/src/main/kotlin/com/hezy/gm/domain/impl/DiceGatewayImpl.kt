package com.hezy.gm.domain.impl

import com.hezy.gm.data.remote.DiceRandomSource
import com.hezy.gm.model.entity.DiceResult
import com.hezy.gm.model.entity.DiceType
import com.hezy.gm.model.gateway.DiceGateway
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DiceGatewayImpl @Inject constructor(
    private val diceRandomSource: DiceRandomSource
) : DiceGateway {

    override suspend fun rollDice(diceType: DiceType, count: Int): Result<DiceResult> = runCatching {
        diceRandomSource.roll(diceType, count)
    }

    override suspend fun rollWithModifier(diceType: DiceType, count: Int, modifier: Int): Result<DiceResult> = runCatching {
        diceRandomSource.rollWithModifier(diceType, count, modifier)
    }
}
