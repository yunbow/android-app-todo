package dev.yunbow.app.todo.feature.todo.data.repository

import dev.yunbow.app.todo.core.common.Result
import dev.yunbow.app.todo.feature.todo.model.TodoItem
import kotlinx.coroutines.flow.Flow

interface TodoRepository {
    fun getAllTodos(): Flow<Result<List<TodoItem>>>
    suspend fun getTodoById(id: Long): Result<TodoItem>
    suspend fun insertTodo(todo: TodoItem): Result<Long>
    suspend fun updateTodo(todo: TodoItem): Result<Unit>
    suspend fun deleteTodo(todo: TodoItem): Result<Unit>
    suspend fun deleteTodoById(id: Long): Result<Unit>
    suspend fun deleteCompletedTodos(): Result<Unit>
}
