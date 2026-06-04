package com.hezy.gm.data.remote

import com.hezy.gm.model.entity.Metric
import com.hezy.gm.model.entity.MetricType
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.random.Random

@Singleton
class MetricRandomSource @Inject constructor() {

    private val random = Random.Default

    fun generate(type: MetricType, count: Int): Metric {
        val results = List(count) { random.nextInt(1, type.sides + 1) }
        return Metric(
            metricType = type,
            count = count,
            results = results,
            total = results.sum()
        )
    }

    fun generateWithModifier(type: MetricType, count: Int, modifier: Int): Metric {
        val baseResult = generate(type, count)
        return baseResult.copy(
            total = baseResult.total + modifier
        )
    }
}
