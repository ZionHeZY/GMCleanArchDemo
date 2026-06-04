package com.hezy.gm.model.usecase.session

import com.hezy.gm.model.entity.SessionLogEntry
import com.hezy.gm.model.gateway.SessionGateway
import javax.inject.Inject

class AddSessionLogUseCase @Inject constructor(
    private val sessionGateway: SessionGateway
) {
    suspend operator fun invoke(sessionId: String, entry: SessionLogEntry): Result<Unit> {
        if (sessionId.isBlank()) {
            return Result.failure(IllegalArgumentException("Session ID cannot be blank"))
        }
        return sessionGateway.addLogEntry(sessionId, entry)
    }
}
