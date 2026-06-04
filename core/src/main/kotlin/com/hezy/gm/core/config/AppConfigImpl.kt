package com.hezy.gm.core.config

import com.hezy.gm.model.config.AppConfig
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppConfigImpl @Inject constructor() : AppConfig {
    override val defaultMetricCount: Int = 1
    override val maxMetricCount: Int = 100
    override val defaultProfileHp: Int = 100
    override val maxProfileLevel: Int = 20
}
