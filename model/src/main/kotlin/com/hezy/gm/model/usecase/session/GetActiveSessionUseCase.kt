package com.hezy.gm.model.usecase.session

import com.hezy.gm.model.entity.GameSession
import com.hezy.gm.model.gateway.SessionGateway
import com.hezy.gm.model.usecase.FlowUseCase
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetActiveSessionUseCase @Inject constructor(
    private val sessionGateway: SessionGateway
) : FlowUseCase<GameSession?>() {

    override fun setupFlow(): Flow<GameSession?> {
        return sessionGateway.observeActiveSession()
    }
}
