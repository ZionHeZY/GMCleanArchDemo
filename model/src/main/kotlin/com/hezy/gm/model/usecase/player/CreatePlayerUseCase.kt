package com.hezy.gm.model.usecase.player

import com.hezy.gm.model.entity.Player
import com.hezy.gm.model.gateway.PlayerGateway
import javax.inject.Inject

class CreatePlayerUseCase @Inject constructor(
    private val playerGateway: PlayerGateway
) {
    suspend operator fun invoke(player: Player): Result<Player> {
        if (player.name.isBlank()) {
            return Result.failure(IllegalArgumentException("Player name cannot be blank"))
        }
        if (player.characterClass.isBlank()) {
            return Result.failure(IllegalArgumentException("Character class cannot be blank"))
        }
        return playerGateway.createPlayer(player)
    }
}
