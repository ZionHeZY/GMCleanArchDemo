package com.hezy.gm.model.entity

data class TaskItem(
    val id: String,
    val title: String,
    val description: String,
    val status: TaskStatus = TaskStatus.NOT_STARTED,
    val assignedProfileIds: List<String> = emptyList(),
    val reward: String = "",
    val createdAt: Long = System.currentTimeMillis()
)
