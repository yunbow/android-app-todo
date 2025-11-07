package dev.yunbow.app.todo.feature.todo.domain.usecase

import dev.yunbow.app.todo.core.common.Result
import dev.yunbow.app.todo.feature.todo.data.repository.TodoRepository
import dev.yunbow.app.todo.feature.todo.model.TodoItem
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAllTodosUseCase @Inject constructor(
    private val repository: TodoRepository
) {
    operator fun invoke(): Flow<Result<List<TodoItem>>> {
        return repository.getAllTodos()
    }
}
