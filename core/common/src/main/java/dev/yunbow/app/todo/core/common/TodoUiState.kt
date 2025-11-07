package dev.yunbow.app.todo.core.common

import dev.yunbow.app.todo.feature.todo.model.TodoItem

sealed interface TodoUiState {
    data object Loading : TodoUiState
    data class Success(val todos: List<TodoItem>) : TodoUiState
    data class Error(val message: String) : TodoUiState
}
