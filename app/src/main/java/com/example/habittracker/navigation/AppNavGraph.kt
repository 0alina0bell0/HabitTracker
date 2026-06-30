package com.example.habittracker.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.habittracker.ui.theme.HabitListViewModel
import com.example.habittracker.ui.theme.habitLlist.MainScreen
import com.example.habittracker.ui.theme.habitСreate.HabitCreateScreen

@Composable
fun AppNavGraph() {

    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.HabitList, builder = {

        composable(Routes.HabitList) {
            MainScreen(navController)
        }
        composable(Routes.HabitCreate) {

            val viewModel: HabitListViewModel = hiltViewModel()

            HabitCreateScreen(
                onBackClick = { navController.popBackStack() },
                onSaveClick = { habit ->
                    viewModel.addHabit(habit)
                    navController.popBackStack()
                }
            )
        }
    }
    )
}