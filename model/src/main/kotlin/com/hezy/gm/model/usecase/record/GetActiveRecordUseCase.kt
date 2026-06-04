package com.hezy.gm.model.usecase.record

import com.hezy.gm.model.entity.ActivityRecord
import com.hezy.gm.model.gateway.RecordGateway
import com.hezy.gm.model.usecase.FlowUseCase
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetActiveRecordUseCase @Inject constructor(
    private val recordGateway: RecordGateway
) : FlowUseCase<ActivityRecord?>() {

    override fun setupFlow(): Flow<ActivityRecord?> {
        return recordGateway.observeActiveRecord()
    }
}
