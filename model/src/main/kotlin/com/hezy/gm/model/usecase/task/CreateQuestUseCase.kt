package com.hezy.gm.model.usecase.task

import com.hezy.gm.model.entity.TaskItem
import com.hezy.gm.model.gateway.TaskGateway
import javax.inject.Inject

class CreateTaskUseCase @Inject constructor(
    private val taskGateway: TaskGateway
) {
    suspend operator fun invoke(task: TaskItem): Result<TaskItem> {
        if (task.title.isBlank()) {
            return Result.failure(IllegalArgumentException("TaskItem title cannot be blank"))
        }
        return taskGateway.createTask(task)
    }
}
