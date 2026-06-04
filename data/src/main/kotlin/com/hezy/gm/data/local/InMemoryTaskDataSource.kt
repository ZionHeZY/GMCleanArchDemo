package com.hezy.gm.data.local

import com.hezy.gm.model.entity.TaskItem
import com.hezy.gm.model.entity.TaskStatus
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InMemoryTaskDataSource @Inject constructor() {

    private val _tasks = MutableStateFlow<List<TaskItem>>(
        listOf(
            TaskItem(
                id = UUID.randomUUID().toString(),
                title = "Review pull request #42",
                description = "Review the architecture changes in the clean-arch module.",
                status = TaskStatus.IN_PROGRESS,
                reward = "Code quality improvement"
            ),
            TaskItem(
                id = UUID.randomUUID().toString(),
                title = "Write documentation",
                description = "Update README with setup instructions and architecture diagram.",
                status = TaskStatus.NOT_STARTED,
                reward = "Team onboarding"
            ),
            TaskItem(
                id = UUID.randomUUID().toString(),
                title = "Deploy to staging",
                description = "Run CI pipeline and deploy latest build to staging environment.",
                status = TaskStatus.COMPLETED,
                reward = "Release readiness"
            )
        )
    )
    val tasks: Flow<List<TaskItem>> = _tasks.asStateFlow()

    fun addTask(task: TaskItem): TaskItem {
        _tasks.update { it + task }
        return task
    }

    fun updateTask(task: TaskItem): TaskItem {
        _tasks.update { list ->
            list.map { if (it.id == task.id) task else it }
        }
        return task
    }

    fun removeTask(taskId: String): Boolean {
        val originalSize = _tasks.value.size
        _tasks.update { it.filter { t -> t.id != taskId } }
        return _tasks.value.size < originalSize
    }

    fun getTaskById(taskId: String): TaskItem? {
        return _tasks.value.find { it.id == taskId }
    }

    fun getAllTasks(): List<TaskItem> = _tasks.value
}
