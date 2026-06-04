package com.hezy.gm.core.config

import com.hezy.gm.model.config.GameConfig
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GameConfigImpl @Inject constructor() : GameConfig {
    override val defaultDiceCount: Int = 1
    override val maxDiceCount: Int = 100
    override val defaultPlayerHp: Int = 100
    override val maxPlayerLevel: Int = 20
}
