package dev.yunbow.app.todo.feature.todo.domain.usecase

import dev.yunbow.app.todo.core.common.Result
import dev.yunbow.app.todo.feature.todo.data.repository.TodoRepository
import javax.inject.Inject

class DeleteCompletedTodosUseCase @Inject constructor(
    private val repository: TodoRepository
) {
    suspend operator fun invoke(): Result<Unit> {
        return repository.deleteCompletedTodos()
    }
}
