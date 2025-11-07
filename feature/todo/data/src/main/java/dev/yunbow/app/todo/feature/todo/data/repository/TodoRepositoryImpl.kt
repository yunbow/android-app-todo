package dev.yunbow.app.todo.feature.todo.data.repository

import dev.yunbow.app.todo.core.common.Result
import dev.yunbow.app.todo.feature.todo.data.local.TodoDao
import dev.yunbow.app.todo.feature.todo.data.local.toEntity
import dev.yunbow.app.todo.feature.todo.data.local.toModel
import dev.yunbow.app.todo.feature.todo.model.TodoItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TodoRepositoryImpl @Inject constructor(
    private val todoDao: TodoDao
) : TodoRepository {
    override fun getAllTodos(): Flow<Result<List<TodoItem>>> {
        return todoDao.getAllTodos()
            .map<List<dev.yunbow.app.todo.feature.todo.data.local.TodoEntity>, Result<List<TodoItem>>> { entities ->
                Result.Success(entities.map { it.toModel() })
            }
            .catch { e ->
                emit(Result.Error(e))
            }
    }

    override suspend fun getTodoById(id: Long): Result<TodoItem> {
        return try {
            val entity = todoDao.getTodoById(id)
            if (entity != null) {
                Result.Success(entity.toModel())
            } else {
                Result.Error(Exception("Todo not found"))
            }
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    override suspend fun insertTodo(todo: TodoItem): Result<Long> {
        return try {
            val id = todoDao.insert(todo.toEntity())
            Result.Success(id)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    override suspend fun updateTodo(todo: TodoItem): Result<Unit> {
        return try {
            todoDao.update(todo.toEntity())
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    override suspend fun deleteTodo(todo: TodoItem): Result<Unit> {
        return try {
            todoDao.delete(todo.toEntity())
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    override suspend fun deleteTodoById(id: Long): Result<Unit> {
        return try {
            todoDao.deleteById(id)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    override suspend fun deleteCompletedTodos(): Result<Unit> {
        return try {
            todoDao.deleteCompletedTodos()
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
}
