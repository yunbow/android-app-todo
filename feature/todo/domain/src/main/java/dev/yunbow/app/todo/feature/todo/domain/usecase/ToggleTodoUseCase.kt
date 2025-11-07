package dev.yunbow.app.todo.feature.todo.domain.usecase

import dev.yunbow.app.todo.core.common.Result
import dev.yunbow.app.todo.feature.todo.data.repository.TodoRepository
import dev.yunbow.app.todo.feature.todo.model.TodoItem
import javax.inject.Inject

class ToggleTodoUseCase @Inject constructor(
    private val repository: TodoRepository
) {
    suspend operator fun invoke(todo: TodoItem): Result<Unit> {
        val updatedTodo = todo.copy(
            isCompleted = !todo.isCompleted,
            updatedAt = System.currentTimeMillis()
        )
        return repository.updateTodo(updatedTodo)
    }
}
