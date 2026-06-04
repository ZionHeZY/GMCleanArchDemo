package com.hezy.gm.data.remote

import com.hezy.gm.model.entity.DiceResult
import com.hezy.gm.model.entity.DiceType
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.random.Random

@Singleton
class DiceRandomSource @Inject constructor() {

    private val random = Random.Default

    fun roll(diceType: DiceType, count: Int): DiceResult {
        val results = List(count) { random.nextInt(1, diceType.sides + 1) }
        return DiceResult(
            diceType = diceType,
            count = count,
            results = results,
            total = results.sum()
        )
    }

    fun rollWithModifier(diceType: DiceType, count: Int, modifier: Int): DiceResult {
        val baseResult = roll(diceType, count)
        return baseResult.copy(
            total = baseResult.total + modifier
        )
    }
}
