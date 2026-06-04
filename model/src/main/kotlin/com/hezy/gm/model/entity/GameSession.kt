package com.hezy.gm.model.entity

data class GameSession(
    val id: String,
    val name: String,
    val startTime: Long = System.currentTimeMillis(),
    val endTime: Long? = null,
    val logEntries: List<SessionLogEntry> = emptyList()
)

data class SessionLogEntry(
    val message: String,
    val timestamp: Long = System.currentTimeMillis(),
    val type: LogEntryType = LogEntryType.INFO
)

enum class LogEntryType {
    INFO,
    ACTION,
    DICE_ROLL,
    QUEST_UPDATE
}
