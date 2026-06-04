package com.hezy.gm.domain.impl

import com.hezy.gm.data.local.InMemoryQuestDataSource
import com.hezy.gm.model.entity.Quest
import com.hezy.gm.model.entity.QuestStatus
import com.hezy.gm.model.gateway.QuestGateway
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class QuestGatewayImpl @Inject constructor(
    private val questDataSource: InMemoryQuestDataSource
) : QuestGateway {

    override suspend fun createQuest(quest: Quest): Result<Quest> = runCatching {
        questDataSource.addQuest(quest)
    }

    override suspend fun updateQuest(quest: Quest): Result<Quest> = runCatching {
        questDataSource.updateQuest(quest)
    }

    override suspend fun deleteQuest(questId: String): Result<Unit> = runCatching {
        val removed = questDataSource.removeQuest(questId)
        if (!removed) throw IllegalStateException("Quest not found")
    }

    override suspend fun getQuestById(questId: String): Result<Quest> = runCatching {
        questDataSource.getQuestById(questId)
            ?: throw IllegalStateException("Quest not found")
    }

    override fun getAllQuests(): Flow<List<Quest>> = flow {
        emit(questDataSource.getAllQuests())
    }

    override fun observeQuests(): Flow<List<Quest>> = questDataSource.quests

    override suspend fun updateQuestStatus(questId: String, status: QuestStatus): Result<Quest> = runCatching {
        val quest = questDataSource.getQuestById(questId)
            ?: throw IllegalStateException("Quest not found")
        questDataSource.updateQuest(quest.copy(status = status))
    }

    override suspend fun assignQuestToPlayers(questId: String, playerIds: List<String>): Result<Quest> = runCatching {
        val quest = questDataSource.getQuestById(questId)
            ?: throw IllegalStateException("Quest not found")
        questDataSource.updateQuest(quest.copy(assignedPlayerIds = playerIds))
    }
}
