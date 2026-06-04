package com.hezy.gm.model.usecase.player

import com.hezy.gm.model.entity.Player
import com.hezy.gm.model.gateway.PlayerGateway
import javax.inject.Inject

class UpdatePlayerUseCase @Inject constructor(
    private val playerGateway: PlayerGateway
) {
    suspend operator fun invoke(player: Player): Result<Player> {
        if (player.name.isBlank()) {
            return Result.failure(IllegalArgumentException("Player name cannot be blank"))
        }
        return playerGateway.updatePlayer(player)
    }
}
