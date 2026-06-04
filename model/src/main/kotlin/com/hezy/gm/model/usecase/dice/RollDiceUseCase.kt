package com.hezy.gm.model.usecase.dice

import com.hezy.gm.model.entity.DiceResult
import com.hezy.gm.model.entity.DiceType
import com.hezy.gm.model.gateway.DiceGateway
import javax.inject.Inject

class RollDiceUseCase @Inject constructor(
    private val diceGateway: DiceGateway
) {
    suspend operator fun invoke(diceType: DiceType, count: Int): Result<DiceResult> {
        if (count <= 0) {
            return Result.failure(IllegalArgumentException("Dice count must be greater than 0"))
        }
        if (count > 100) {
            return Result.failure(IllegalArgumentException("Dice count cannot exceed 100"))
        }
        return diceGateway.rollDice(diceType, count)
    }
}
