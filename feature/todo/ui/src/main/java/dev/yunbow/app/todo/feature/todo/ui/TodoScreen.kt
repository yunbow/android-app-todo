package dev.yunbow.app.todo.feature.todo.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import dev.yunbow.app.todo.core.common.TodoFilter
import dev.yunbow.app.todo.core.common.TodoUiState
import dev.yunbow.app.todo.core.ui.component.FilterChips
import dev.yunbow.app.todo.core.ui.component.TodoDialog
import dev.yunbow.app.todo.core.ui.component.TodoList

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Suppress("DEPRECATION")
fun TodoScreen(
    viewModel: TodoViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val filter by viewModel.filter.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }
    var editingTodo by remember { mutableStateOf<dev.yunbow.app.todo.feature.todo.model.TodoItem?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("TODO List") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddDialog = true }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add TODO")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // フィルタボタン
            FilterChips(
                currentFilter = filter,
                onFilterChange = { viewModel.setFilter(it) },
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )

            // 完了済みクリアボタン
            if (filter == TodoFilter.COMPLETED || filter == TodoFilter.ALL) {
                Button(
                    onClick = { viewModel.deleteCompletedTodos() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("完了済みをクリア")
                }
            }

            when (val state = uiState) {
                is TodoUiState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
                is TodoUiState.Success -> {
                    if (state.todos.isEmpty()) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = when (filter) {
                                    TodoFilter.ALL -> "TODOがありません"
                                    TodoFilter.ACTIVE -> "アクティブなTODOがありません"
                                    TodoFilter.COMPLETED -> "完了済みTODOがありません"
                                },
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }
                    } else {
                        TodoList(
                            todos = state.todos,
                            onToggleTodo = { viewModel.toggleTodo(it) },
                            onDeleteTodo = { viewModel.deleteTodo(it.id) },
                            onEditTodo = { editingTodo = it }
                        )
                    }
                }
                is TodoUiState.Error -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Error: ${state.message}",
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
            }
        }

        if (showAddDialog) {
            TodoDialog(
                title = "TODO追加",
                initialTitle = "",
                initialDescription = "",
                onDismiss = { showAddDialog = false },
                onConfirm = { title, description ->
                    viewModel.addTodo(title, description)
                    showAddDialog = false
                }
            )
        }

        editingTodo?.let { todo ->
            TodoDialog(
                title = "TODO編集",
                initialTitle = todo.title,
                initialDescription = todo.description,
                onDismiss = { editingTodo = null },
                onConfirm = { title, description ->
                    viewModel.updateTodo(
                        todo.copy(
                            title = title,
                            description = description
                        )
                    )
                    editingTodo = null
                }
            )
        }
    }
}
