package com.hezy.gm.model.usecase.record

import com.hezy.gm.model.entity.RecordEntry
import com.hezy.gm.model.gateway.RecordGateway
import javax.inject.Inject

class AddRecordEntryUseCase @Inject constructor(
    private val recordGateway: RecordGateway
) {
    suspend operator fun invoke(recordId: String, entry: RecordEntry): Result<Unit> {
        if (recordId.isBlank()) {
            return Result.failure(IllegalArgumentException("Record ID cannot be blank"))
        }
        return recordGateway.addLogEntry(recordId, entry)
    }
}
