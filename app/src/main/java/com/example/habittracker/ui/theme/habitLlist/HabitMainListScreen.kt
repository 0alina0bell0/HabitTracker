package com.example.habittracker.ui.theme.habitLlist



import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.habittracker.navigation.Routes
import com.example.habittracker.ui.theme.HabitListViewModel
import com.example.habittracker.ui.theme.Pink80

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MainScreen(
    navController: NavController,
    viewModel: HabitListViewModel = hiltViewModel()
) {

    val habits by viewModel.allHabits.collectAsStateWithLifecycle()

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate(Routes.HabitCreate) },
                containerColor = Pink80,
            ) {
                Icon(Icons.Default.Add, contentDescription = null)
            }
        }
    ) { innerPadding ->
        LazyColumn(
            contentPadding = innerPadding,
            modifier = Modifier.fillMaxSize()
        ) {

            items(habits) { habit ->
                HabitItem(
                    habit = habit,
                    onCheckedChange = { habit, isChecked ->
                        viewModel.updateHabit(habit, isChecked)
                    },
                    onDelete = { viewModel.deleteHabit(habit) }
                )
            }
        }
    }
}
