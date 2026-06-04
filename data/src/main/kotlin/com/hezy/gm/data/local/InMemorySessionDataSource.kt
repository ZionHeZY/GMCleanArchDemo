package com.hezy.gm.data.local

import com.hezy.gm.model.entity.GameSession
import com.hezy.gm.model.entity.SessionLogEntry
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InMemorySessionDataSource @Inject constructor() {

    private val _sessions = MutableStateFlow<List<GameSession>>(emptyList())
    val sessions: Flow<List<GameSession>> = _sessions.asStateFlow()

    private val _activeSession = MutableStateFlow<GameSession?>(null)
    val activeSession: Flow<GameSession?> = _activeSession.asStateFlow()

    fun createSession(name: String): GameSession {
        val session = GameSession(
            id = UUID.randomUUID().toString(),
            name = name,
            logEntries = listOf(
                SessionLogEntry(message = "Session '$name' started")
            )
        )
        _sessions.update { it + session }
        _activeSession.value = session
        return session
    }

    fun endSession(sessionId: String): GameSession? {
        val session = _sessions.value.find { it.id == sessionId } ?: return null
        val endedSession = session.copy(
            endTime = System.currentTimeMillis(),
            logEntries = session.logEntries + SessionLogEntry(message = "Session ended")
        )
        _sessions.update { list ->
            list.map { if (it.id == sessionId) endedSession else it }
        }
        if (_activeSession.value?.id == sessionId) {
            _activeSession.value = null
        }
        return endedSession
    }

    fun getSessionById(sessionId: String): GameSession? {
        return _sessions.value.find { it.id == sessionId }
    }

    fun addLogEntry(sessionId: String, entry: SessionLogEntry): Boolean {
        val session = _sessions.value.find { it.id == sessionId } ?: return false
        _sessions.update { list ->
            list.map {
                if (it.id == sessionId) it.copy(logEntries = it.logEntries + entry)
                else it
            }
        }
        if (_activeSession.value?.id == sessionId) {
            _activeSession.value = _sessions.value.find { it.id == sessionId }
        }
        return true
    }
}
