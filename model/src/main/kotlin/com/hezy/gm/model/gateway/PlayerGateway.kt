package com.hezy.gm.model.gateway

import com.hezy.gm.model.entity.Player
import kotlinx.coroutines.flow.Flow

interface PlayerGateway {
    suspend fun createPlayer(player: Player): Result<Player>
    suspend fun updatePlayer(player: Player): Result<Player>
    suspend fun deletePlayer(playerId: String): Result<Unit>
    suspend fun getPlayerById(playerId: String): Result<Player>
    fun getAllPlayers(): Flow<List<Player>>
    fun observePlayers(): Flow<List<Player>>
}
