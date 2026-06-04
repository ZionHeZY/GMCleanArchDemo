package com.hezy.gm.domain.impl

import com.hezy.gm.data.local.InMemoryTaskDataSource
import com.hezy.gm.model.entity.TaskItem
import com.hezy.gm.model.entity.TaskStatus
import com.hezy.gm.model.gateway.TaskGateway
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TaskGatewayImpl @Inject constructor(
    private val taskDataSource: InMemoryTaskDataSource
) : TaskGateway {

    override suspend fun createTask(quest: TaskItem): Result<TaskItem> = runCatching {
        taskDataSource.addTask(quest)
    }

    override suspend fun updateTask(quest: TaskItem): Result<TaskItem> = runCatching {
        taskDataSource.updateTask(quest)
    }

    override suspend fun deleteTask(taskId: String): Result<Unit> = runCatching {
        val removed = taskDataSource.removeTask(taskId)
        if (!removed) throw IllegalStateException("TaskItem not found")
    }

    override suspend fun getTaskById(taskId: String): Result<TaskItem> = runCatching {
        taskDataSource.getTaskById(taskId)
            ?: throw IllegalStateException("TaskItem not found")
    }

    override fun getAllTasks(): Flow<List<TaskItem>> = flow {
        emit(taskDataSource.getAllTasks())
    }

    override fun observeTasks(): Flow<List<TaskItem>> = taskDataSource.tasks

    override suspend fun updateTaskStatus(taskId: String, status: TaskStatus): Result<TaskItem> = runCatching {
        val quest = taskDataSource.getTaskById(taskId)
            ?: throw IllegalStateException("TaskItem not found")
        taskDataSource.updateTask(quest.copy(status = status))
    }

    override suspend fun assignTaskToProfiles(taskId: String, profileIds: List<String>): Result<TaskItem> = runCatching {
        val quest = taskDataSource.getTaskById(taskId)
            ?: throw IllegalStateException("TaskItem not found")
        taskDataSource.updateTask(quest.copy(assignedProfileIds = profileIds))
    }
}
