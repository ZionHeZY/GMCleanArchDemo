package com.hezy.gm.domain.impl

import com.hezy.gm.data.remote.MetricRandomSource
import com.hezy.gm.model.entity.Metric
import com.hezy.gm.model.entity.MetricType
import com.hezy.gm.model.gateway.MetricGateway
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MetricGatewayImpl @Inject constructor(
    private val metricRandomSource: MetricRandomSource
) : MetricGateway {

    override suspend fun generateMetric(metricType: MetricType, count: Int): Result<Metric> = runCatching {
        metricRandomSource.generate(metricType, count)
    }

    override suspend fun rollWithModifier(metricType: MetricType, count: Int, modifier: Int): Result<Metric> = runCatching {
        metricRandomSource.generateWithModifier(metricType, count, modifier)
    }
}
