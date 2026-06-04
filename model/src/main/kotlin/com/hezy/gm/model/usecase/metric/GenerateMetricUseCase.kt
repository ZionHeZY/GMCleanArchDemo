package com.hezy.gm.model.usecase.metric

import com.hezy.gm.model.entity.Metric
import com.hezy.gm.model.entity.MetricType
import com.hezy.gm.model.gateway.MetricGateway
import javax.inject.Inject

class GenerateMetricUseCase @Inject constructor(
    private val metricGateway: MetricGateway
) {
    suspend operator fun invoke(metricType: MetricType, count: Int): Result<Metric> {
        if (count <= 0) {
            return Result.failure(IllegalArgumentException("Metric count must be greater than 0"))
        }
        if (count > 100) {
            return Result.failure(IllegalArgumentException("Metric count cannot exceed 100"))
        }
        return metricGateway.generateMetric(metricType, count)
    }
}
