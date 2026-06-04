package com.hezy.gm.model.entity

data class Profile(
    val id: String,
    val name: String,
    val role: String,
    val level: Int = 1,
    val hp: Int = 100,
    val maxHp: Int = 100,
    val meta: ProfileMeta = ProfileMeta(),
    val createdAt: Long = System.currentTimeMillis()
)
