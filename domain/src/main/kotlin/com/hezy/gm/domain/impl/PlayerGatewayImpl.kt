package com.hezy.gm.domain.impl

import com.hezy.gm.data.local.InMemoryPlayerDataSource
import com.hezy.gm.model.entity.Player
import com.hezy.gm.model.gateway.PlayerGateway
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PlayerGatewayImpl @Inject constructor(
    private val playerDataSource: InMemoryPlayerDataSource
) : PlayerGateway {

    override suspend fun createPlayer(player: Player): Result<Player> = runCatching {
        playerDataSource.addPlayer(player)
    }

    override suspend fun updatePlayer(player: Player): Result<Player> = runCatching {
        playerDataSource.updatePlayer(player)
    }

    override suspend fun deletePlayer(playerId: String): Result<Unit> = runCatching {
        val removed = playerDataSource.removePlayer(playerId)
        if (!removed) throw IllegalStateException("Player not found")
    }

    override suspend fun getPlayerById(playerId: String): Result<Player> = runCatching {
        playerDataSource.getPlayerById(playerId)
            ?: throw IllegalStateException("Player not found")
    }

    override fun getAllPlayers(): Flow<List<Player>> = flow {
        emit(playerDataSource.getAllPlayers())
    }

    override fun observePlayers(): Flow<List<Player>> = playerDataSource.players
}
