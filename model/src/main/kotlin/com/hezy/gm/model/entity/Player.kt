package com.hezy.gm.model.entity

data class Player(
    val id: String,
    val name: String,
    val characterClass: String,
    val level: Int = 1,
    val hp: Int = 100,
    val maxHp: Int = 100,
    val attributes: CharacterAttributes = CharacterAttributes(),
    val createdAt: Long = System.currentTimeMillis()
)
