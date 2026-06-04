package com.hezy.gm.model.usecase.session

import com.hezy.gm.model.entity.GameSession
import com.hezy.gm.model.gateway.SessionGateway
import javax.inject.Inject

class CreateSessionUseCase @Inject constructor(
    private val sessionGateway: SessionGateway
) {
    suspend operator fun invoke(name: String): Result<GameSession> {
        if (name.isBlank()) {
            return Result.failure(IllegalArgumentException("Session name cannot be blank"))
        }
        return sessionGateway.createSession(name)
    }
}
