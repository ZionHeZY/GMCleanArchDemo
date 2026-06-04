package com.hezy.gm.model.usecase.player

import com.hezy.gm.model.gateway.PlayerGateway
import javax.inject.Inject

class DeletePlayerUseCase @Inject constructor(
    private val playerGateway: PlayerGateway
) {
    suspend operator fun invoke(playerId: String): Result<Unit> {
        if (playerId.isBlank()) {
            return Result.failure(IllegalArgumentException("Player ID cannot be blank"))
        }
        return playerGateway.deletePlayer(playerId)
    }
}
