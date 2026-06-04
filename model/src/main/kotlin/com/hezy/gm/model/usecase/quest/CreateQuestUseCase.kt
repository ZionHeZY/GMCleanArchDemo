package com.hezy.gm.model.usecase.quest

import com.hezy.gm.model.entity.Quest
import com.hezy.gm.model.gateway.QuestGateway
import javax.inject.Inject

class CreateQuestUseCase @Inject constructor(
    private val questGateway: QuestGateway
) {
    suspend operator fun invoke(quest: Quest): Result<Quest> {
        if (quest.title.isBlank()) {
            return Result.failure(IllegalArgumentException("Quest title cannot be blank"))
        }
        return questGateway.createQuest(quest)
    }
}
