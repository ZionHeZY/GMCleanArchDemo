package com.hezy.gm.model.entity

data class Quest(
    val id: String,
    val title: String,
    val description: String,
    val status: QuestStatus = QuestStatus.NOT_STARTED,
    val assignedPlayerIds: List<String> = emptyList(),
    val reward: String = "",
    val createdAt: Long = System.currentTimeMillis()
)
