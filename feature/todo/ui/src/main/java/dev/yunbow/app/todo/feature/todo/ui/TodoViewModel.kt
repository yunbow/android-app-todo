package dev.yunbow.app.todo.feature.todo.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.yunbow.app.todo.core.common.Result
import dev.yunbow.app.todo.core.common.TodoFilter
import dev.yunbow.app.todo.core.common.TodoUiState
import dev.yunbow.app.todo.feature.todo.domain.usecase.AddTodoUseCase
import dev.yunbow.app.todo.feature.todo.domain.usecase.DeleteCompletedTodosUseCase
import dev.yunbow.app.todo.feature.todo.domain.usecase.DeleteTodoUseCase
import dev.yunbow.app.todo.feature.todo.domain.usecase.GetAllTodosUseCase
import dev.yunbow.app.todo.feature.todo.domain.usecase.ToggleTodoUseCase
import dev.yunbow.app.todo.feature.todo.domain.usecase.UpdateTodoUseCase
import dev.yunbow.app.todo.feature.todo.model.TodoItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TodoViewModel @Inject constructor(
    private val getAllTodosUseCase: GetAllTodosUseCase,
    private val addTodoUseCase: AddTodoUseCase,
    private val updateTodoUseCase: UpdateTodoUseCase,
    private val deleteTodoUseCase: DeleteTodoUseCase,
    private val toggleTodoUseCase: ToggleTodoUseCase,
    private val deleteCompletedTodosUseCase: DeleteCompletedTodosUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<TodoUiState>(TodoUiState.Loading)
    val uiState: StateFlow<TodoUiState> = _uiState.asStateFlow()

    private val _filter = MutableStateFlow(TodoFilter.ALL)
    val filter: StateFlow<TodoFilter> = _filter.asStateFlow()

    init {
        loadTodos()
    }

    private fun loadTodos() {
        viewModelScope.launch {
            combine(
                getAllTodosUseCase(),
                _filter
            ) { result, filter ->
                when (result) {
                    is Result.Success -> {
                        val filteredTodos = when (filter) {
                            TodoFilter.ALL -> result.data
                            TodoFilter.ACTIVE -> result.data.filter { !it.isCompleted }
                            TodoFilter.COMPLETED -> result.data.filter { it.isCompleted }
                        }
                        TodoUiState.Success(filteredTodos)
                    }
                    is Result.Error -> TodoUiState.Error(result.exception.message ?: "Unknown error")
                    is Result.Loading -> TodoUiState.Loading
                }
            }.collect { state ->
                _uiState.value = state
            }
        }
    }

    fun setFilter(filter: TodoFilter) {
        _filter.value = filter
    }

    fun addTodo(title: String, description: String) {
        viewModelScope.launch {
            when (addTodoUseCase(title, description)) {
                is Result.Success -> {
                    // Success - Flow will automatically update
                }
                is Result.Error -> {
                    // Handle error if needed
                }
                else -> {}
            }
        }
    }

    fun updateTodo(todo: TodoItem) {
        viewModelScope.launch {
            updateTodoUseCase(todo)
        }
    }

    fun toggleTodo(todo: TodoItem) {
        viewModelScope.launch {
            toggleTodoUseCase(todo)
        }
    }

    fun deleteTodo(id: Long) {
        viewModelScope.launch {
            deleteTodoUseCase(id)
        }
    }

    fun deleteCompletedTodos() {
        viewModelScope.launch {
            deleteCompletedTodosUseCase()
        }
    }
}
