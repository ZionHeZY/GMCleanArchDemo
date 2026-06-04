package com.hezy.gm.model.gateway

import com.hezy.gm.model.entity.GameSession
import com.hezy.gm.model.entity.SessionLogEntry
import kotlinx.coroutines.flow.Flow

interface SessionGateway {
    suspend fun createSession(name: String): Result<GameSession>
    suspend fun endSession(sessionId: String): Result<GameSession>
    suspend fun getSessionById(sessionId: String): Result<GameSession>
    fun getAllSessions(): Flow<List<GameSession>>
    fun observeActiveSession(): Flow<GameSession?>
    suspend fun addLogEntry(sessionId: String, entry: SessionLogEntry): Result<Unit>
}
