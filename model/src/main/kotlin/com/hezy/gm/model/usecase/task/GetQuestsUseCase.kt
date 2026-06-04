package com.hezy.gm.model.usecase.task

import com.hezy.gm.model.entity.TaskItem
import com.hezy.gm.model.gateway.TaskGateway
import com.hezy.gm.model.usecase.FlowUseCase
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTasksUseCase @Inject constructor(
    private val taskGateway: TaskGateway
) : FlowUseCase<List<TaskItem>>() {

    override fun setupFlow(): Flow<List<TaskItem>> {
        return taskGateway.observeTasks()
    }
}
