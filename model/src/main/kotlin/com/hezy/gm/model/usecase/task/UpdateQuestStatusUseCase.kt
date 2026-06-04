package com.hezy.gm.model.usecase.task

import com.hezy.gm.model.entity.TaskStatus
import com.hezy.gm.model.gateway.TaskGateway
import javax.inject.Inject

class UpdateTaskStatusUseCase @Inject constructor(
    private val taskGateway: TaskGateway
) {
    suspend operator fun invoke(taskId: String, status: TaskStatus): Result<Unit> {
        if (taskId.isBlank()) {
            return Result.failure(IllegalArgumentException("TaskItem ID cannot be blank"))
        }
        return taskGateway.updateTaskStatus(taskId, status).map { }
    }
}
