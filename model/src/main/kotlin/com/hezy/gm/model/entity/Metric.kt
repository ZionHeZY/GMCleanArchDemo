package com.hezy.gm.model.entity

data class Metric(
    val metricType: MetricType,
    val count: Int,
    val results: List<Int>,
    val total: Int,
    val timestamp: Long = System.currentTimeMillis()
)
