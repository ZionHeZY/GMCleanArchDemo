package com.hezy.gm.data.local

import com.hezy.gm.model.entity.Quest
import com.hezy.gm.model.entity.QuestStatus
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InMemoryQuestDataSource @Inject constructor() {

    private val _quests = MutableStateFlow<List<Quest>>(
        listOf(
            Quest(
                id = UUID.randomUUID().toString(),
                title = "Rescue the Princess",
                description = "The princess has been kidnapped by a dragon. Rescue her from the mountain lair.",
                status = QuestStatus.IN_PROGRESS,
                reward = "500 gold + Royal Favor"
            ),
            Quest(
                id = UUID.randomUUID().toString(),
                title = "Clear the Goblin Cave",
                description = "Goblins have been raiding nearby farms. Clear their cave.",
                status = QuestStatus.NOT_STARTED,
                reward = "200 gold"
            ),
            Quest(
                id = UUID.randomUUID().toString(),
                title = "Find the Lost Artifact",
                description = "An ancient artifact has been lost in the ruins.",
                status = QuestStatus.COMPLETED,
                reward = "Magic Item"
            )
        )
    )
    val quests: Flow<List<Quest>> = _quests.asStateFlow()

    fun addQuest(quest: Quest): Quest {
        _quests.update { it + quest }
        return quest
    }

    fun updateQuest(quest: Quest): Quest {
        _quests.update { list ->
            list.map { if (it.id == quest.id) quest else it }
        }
        return quest
    }

    fun removeQuest(questId: String): Boolean {
        val originalSize = _quests.value.size
        _quests.update { it.filter { q -> q.id != questId } }
        return _quests.value.size < originalSize
    }

    fun getQuestById(questId: String): Quest? {
        return _quests.value.find { it.id == questId }
    }

    fun getAllQuests(): List<Quest> = _quests.value
}
