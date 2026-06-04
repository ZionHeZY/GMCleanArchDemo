package com.hezy.gm.domain.impl

import com.hezy.gm.data.local.InMemorySessionDataSource
import com.hezy.gm.model.entity.GameSession
import com.hezy.gm.model.entity.SessionLogEntry
import com.hezy.gm.model.gateway.SessionGateway
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SessionGatewayImpl @Inject constructor(
    private val sessionDataSource: InMemorySessionDataSource
) : SessionGateway {

    override suspend fun createSession(name: String): Result<GameSession> = runCatching {
        sessionDataSource.createSession(name)
    }

    override suspend fun endSession(sessionId: String): Result<GameSession> = runCatching {
        sessionDataSource.endSession(sessionId)
            ?: throw IllegalStateException("Session not found")
    }

    override suspend fun getSessionById(sessionId: String): Result<GameSession> = runCatching {
        sessionDataSource.getSessionById(sessionId)
            ?: throw IllegalStateException("Session not found")
    }

    override fun getAllSessions(): Flow<List<GameSession>> = sessionDataSource.sessions

    override fun observeActiveSession(): Flow<GameSession?> = sessionDataSource.activeSession

    override suspend fun addLogEntry(sessionId: String, entry: SessionLogEntry): Result<Unit> = runCatching {
        val added = sessionDataSource.addLogEntry(sessionId, entry)
        if (!added) throw IllegalStateException("Session not found")
    }
}
