package com.hezy.gm.model.usecase.quest

import com.hezy.gm.model.entity.QuestStatus
import com.hezy.gm.model.gateway.QuestGateway
import javax.inject.Inject

class UpdateQuestStatusUseCase @Inject constructor(
    private val questGateway: QuestGateway
) {
    suspend operator fun invoke(questId: String, status: QuestStatus): Result<Unit> {
        if (questId.isBlank()) {
            return Result.failure(IllegalArgumentException("Quest ID cannot be blank"))
        }
        return questGateway.updateQuestStatus(questId, status).map { }
    }
}
