package com.hezy.gm.model.usecase.player

import com.hezy.gm.model.entity.Player
import com.hezy.gm.model.gateway.PlayerGateway
import com.hezy.gm.model.usecase.FlowUseCase
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetPlayersUseCase @Inject constructor(
    private val playerGateway: PlayerGateway
) : FlowUseCase<List<Player>>() {

    override fun setupFlow(): Flow<List<Player>> {
        return playerGateway.observePlayers()
    }
}
