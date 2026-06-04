package com.hezy.gm.model.gateway

import com.hezy.gm.model.entity.TaskItem
import com.hezy.gm.model.entity.TaskStatus
import kotlinx.coroutines.flow.Flow

interface TaskGateway {
    suspend fun createTask(task: TaskItem): Result<TaskItem>
    suspend fun updateTask(task: TaskItem): Result<TaskItem>
    suspend fun deleteTask(taskId: String): Result<Unit>
    suspend fun getTaskById(taskId: String): Result<TaskItem>
    fun getAllTasks(): Flow<List<TaskItem>>
    fun observeTasks(): Flow<List<TaskItem>>
    suspend fun updateTaskStatus(taskId: String, status: TaskStatus): Result<TaskItem>
    suspend fun assignTaskToProfiles(taskId: String, profileIds: List<String>): Result<TaskItem>
}
