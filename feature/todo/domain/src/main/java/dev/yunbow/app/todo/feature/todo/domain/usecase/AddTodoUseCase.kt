package dev.yunbow.app.todo.feature.todo.domain.usecase

import dev.yunbow.app.todo.core.common.Result
import dev.yunbow.app.todo.feature.todo.data.repository.TodoRepository
import dev.yunbow.app.todo.feature.todo.model.TodoItem
import javax.inject.Inject

class AddTodoUseCase @Inject constructor(
    private val repository: TodoRepository
) {
    suspend operator fun invoke(title: String, description: String): Result<Long> {
        val todo = TodoItem(
            title = title,
            description = description
        )
        return repository.insertTodo(todo)
    }
}
