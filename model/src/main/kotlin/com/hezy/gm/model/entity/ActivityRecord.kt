package com.hezy.gm.model.entity

data class ActivityRecord(
    val id: String,
    val name: String,
    val startTime: Long = System.currentTimeMillis(),
    val endTime: Long? = null,
    val logEntries: List<RecordEntry> = emptyList()
)

data class RecordEntry(
    val message: String,
    val timestamp: Long = System.currentTimeMillis(),
    val type: RecordType = RecordType.INFO
)

enum class RecordType {
    INFO,
    ACTION,
    DICE_ROLL,
    QUEST_UPDATE
}
