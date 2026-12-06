package com.example.todolist.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.todolist.presentation.ui.screen.TodoDetailScreen
import com.example.todolist.presentation.ui.screen.TodoListScreen
import com.example.todolist.presentation.viewmodel.TodoViewModel

private const val LIST = "list"
private const val ID = "id"
private const val DETAIL = "detail"

@Composable
fun TodoNavHost(viewModel: TodoViewModel, modifier: Modifier = Modifier) {
    val controller = rememberNavController()
    val state by viewModel.state.collectAsStateWithLifecycle()

    NavHost(controller, startDestination = LIST, modifier = modifier.fillMaxSize()) {
        composable(LIST) {
            TodoListScreen(
                state = state,
                onOpen = { id -> controller.navigate("$DETAIL/$id") { launchSingleTop = true } },
                onToggle = viewModel::toggle,
                onRetry = viewModel::reload,
            )
        }
        composable("$DETAIL/{$ID}", arguments = listOf(navArgument(ID) { type = NavType.IntType })) { entry ->
            val id = requireNotNull(entry.arguments).getInt(ID)
            TodoDetailScreen(state, id, onBack = { controller.popBackStack() }, onRetry = viewModel::reload)
        }
    }
}
