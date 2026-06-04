package com.hezy.gm.model.usecase.record

import com.hezy.gm.model.entity.ActivityRecord
import com.hezy.gm.model.gateway.RecordGateway
import javax.inject.Inject

class CreateRecordUseCase @Inject constructor(
    private val recordGateway: RecordGateway
) {
    suspend operator fun invoke(name: String): Result<ActivityRecord> {
        if (name.isBlank()) {
            return Result.failure(IllegalArgumentException("Record name cannot be blank"))
        }
        return recordGateway.createRecord(name)
    }
}
