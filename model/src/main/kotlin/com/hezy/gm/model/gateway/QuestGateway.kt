package com.hezy.gm.model.gateway

import com.hezy.gm.model.entity.Quest
import com.hezy.gm.model.entity.QuestStatus
import kotlinx.coroutines.flow.Flow

interface QuestGateway {
    suspend fun createQuest(quest: Quest): Result<Quest>
    suspend fun updateQuest(quest: Quest): Result<Quest>
    suspend fun deleteQuest(questId: String): Result<Unit>
    suspend fun getQuestById(questId: String): Result<Quest>
    fun getAllQuests(): Flow<List<Quest>>
    fun observeQuests(): Flow<List<Quest>>
    suspend fun updateQuestStatus(questId: String, status: QuestStatus): Result<Quest>
    suspend fun assignQuestToPlayers(questId: String, playerIds: List<String>): Result<Quest>
}
