package com.hezy.gm.data.local

import com.hezy.gm.model.entity.CharacterAttributes
import com.hezy.gm.model.entity.Player
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InMemoryPlayerDataSource @Inject constructor() {

    private val _players = MutableStateFlow<List<Player>>(
        listOf(
            Player(
                id = UUID.randomUUID().toString(),
                name = "Arthur",
                characterClass = "Paladin",
                level = 5,
                hp = 85,
                maxHp = 100,
                attributes = CharacterAttributes(strength = 16, constitution = 14, charisma = 15)
            ),
            Player(
                id = UUID.randomUUID().toString(),
                name = "Merlin",
                characterClass = "Wizard",
                level = 7,
                hp = 45,
                maxHp = 60,
                attributes = CharacterAttributes(intelligence = 18, wisdom = 16)
            ),
            Player(
                id = UUID.randomUUID().toString(),
                name = "Luna",
                characterClass = "Ranger",
                level = 4,
                hp = 72,
                maxHp = 80,
                attributes = CharacterAttributes(dexterity = 17, wisdom = 14)
            )
        )
    )
    val players: Flow<List<Player>> = _players.asStateFlow()

    fun addPlayer(player: Player): Player {
        _players.update { it + player }
        return player
    }

    fun updatePlayer(player: Player): Player {
        _players.update { list ->
            list.map { if (it.id == player.id) player else it }
        }
        return player
    }

    fun removePlayer(playerId: String): Boolean {
        val originalSize = _players.value.size
        _players.update { it.filter { p -> p.id != playerId } }
        return _players.value.size < originalSize
    }

    fun getPlayerById(playerId: String): Player? {
        return _players.value.find { it.id == playerId }
    }

    fun getAllPlayers(): List<Player> = _players.value
}
