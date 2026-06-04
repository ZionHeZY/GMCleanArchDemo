package com.hezy.gm.model.usecase.quest

import com.hezy.gm.model.entity.Quest
import com.hezy.gm.model.gateway.QuestGateway
import com.hezy.gm.model.usecase.FlowUseCase
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetQuestsUseCase @Inject constructor(
    private val questGateway: QuestGateway
) : FlowUseCase<List<Quest>>() {

    override fun setupFlow(): Flow<List<Quest>> {
        return questGateway.observeQuests()
    }
}
