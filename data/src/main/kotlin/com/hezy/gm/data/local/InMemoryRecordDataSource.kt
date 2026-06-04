package com.hezy.gm.data.local

import com.hezy.gm.model.entity.ActivityRecord
import com.hezy.gm.model.entity.RecordEntry
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InMemoryRecordDataSource @Inject constructor() {

    private val _records = MutableStateFlow<List<ActivityRecord>>(emptyList())
    val records: Flow<List<ActivityRecord>> = _records.asStateFlow()

    private val _activeRecord = MutableStateFlow<ActivityRecord?>(null)
    val activeRecord: Flow<ActivityRecord?> = _activeRecord.asStateFlow()

    fun createRecord(name: String): ActivityRecord {
        val record = ActivityRecord(
            id = UUID.randomUUID().toString(),
            name = name,
            logEntries = listOf(
                RecordEntry(message = "Record '$name' started")
            )
        )
        _records.update { it + record }
        _activeRecord.value = record
        return record
    }

    fun endRecord(recordId: String): ActivityRecord? {
        val record = _records.value.find { it.id == recordId } ?: return null
        val endedRecord = record.copy(
            endTime = System.currentTimeMillis(),
            logEntries = record.logEntries + RecordEntry(message = "Record ended")
        )
        _records.update { list ->
            list.map { if (it.id == recordId) endedRecord else it }
        }
        if (_activeRecord.value?.id == recordId) {
            _activeRecord.value = null
        }
        return endedRecord
    }

    fun getRecordById(recordId: String): ActivityRecord? {
        return _records.value.find { it.id == recordId }
    }

    fun addLogEntry(recordId: String, entry: RecordEntry): Boolean {
        val record = _records.value.find { it.id == recordId } ?: return false
        _records.update { list ->
            list.map {
                if (it.id == recordId) it.copy(logEntries = it.logEntries + entry)
                else it
            }
        }
        if (_activeRecord.value?.id == recordId) {
            _activeRecord.value = _records.value.find { it.id == recordId }
        }
        return true
    }
}
