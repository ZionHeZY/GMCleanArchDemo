package com.hezy.gm.model.gateway

import com.hezy.gm.model.entity.ActivityRecord
import com.hezy.gm.model.entity.RecordEntry
import kotlinx.coroutines.flow.Flow

interface RecordGateway {
    suspend fun createRecord(name: String): Result<ActivityRecord>
    suspend fun endRecord(recordId: String): Result<ActivityRecord>
    suspend fun getRecordById(recordId: String): Result<ActivityRecord>
    fun getAllRecords(): Flow<List<ActivityRecord>>
    fun observeActiveRecord(): Flow<ActivityRecord?>
    suspend fun addLogEntry(recordId: String, entry: RecordEntry): Result<Unit>
}
