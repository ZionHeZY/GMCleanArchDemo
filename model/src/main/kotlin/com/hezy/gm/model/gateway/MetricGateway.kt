package com.hezy.gm.model.gateway

import com.hezy.gm.model.entity.Metric
import com.hezy.gm.model.entity.MetricType

interface MetricGateway {
    suspend fun generateMetric(metricType: MetricType, count: Int): Result<Metric>
    suspend fun rollWithModifier(metricType: MetricType, count: Int, modifier: Int): Result<Metric>
}
