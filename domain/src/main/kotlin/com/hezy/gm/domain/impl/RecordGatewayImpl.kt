package com.hezy.gm.domain.impl

import com.hezy.gm.data.local.InMemoryRecordDataSource
import com.hezy.gm.model.entity.ActivityRecord
import com.hezy.gm.model.entity.RecordEntry
import com.hezy.gm.model.gateway.RecordGateway
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RecordGatewayImpl @Inject constructor(
    private val recordDataSource: InMemoryRecordDataSource
) : RecordGateway {

    override suspend fun createRecord(name: String): Result<ActivityRecord> = runCatching {
        recordDataSource.createRecord(name)
    }

    override suspend fun endRecord(recordId: String): Result<ActivityRecord> = runCatching {
        recordDataSource.endRecord(recordId)
            ?: throw IllegalStateException("Record not found")
    }

    override suspend fun getRecordById(recordId: String): Result<ActivityRecord> = runCatching {
        recordDataSource.getRecordById(recordId)
            ?: throw IllegalStateException("Record not found")
    }

    override fun getAllRecords(): Flow<List<ActivityRecord>> = recordDataSource.records

    override fun observeActiveRecord(): Flow<ActivityRecord?> = recordDataSource.activeRecord

    override suspend fun addLogEntry(recordId: String, entry: RecordEntry): Result<Unit> = runCatching {
        val added = recordDataSource.addLogEntry(recordId, entry)
        if (!added) throw IllegalStateException("Record not found")
    }
}
