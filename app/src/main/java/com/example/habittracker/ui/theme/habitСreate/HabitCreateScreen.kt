package com.example.habittracker.ui.theme.habitСreate

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.habittracker.data.HabitCategory
import com.example.habittracker.data.HabitEntity
import com.example.habittracker.data.HabitFrequency
import com.example.habittracker.domain.Habit
import com.example.habittracker.ui.theme.HabitCreateViewModel
import java.time.DayOfWeek

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HabitCreateScreen(
    onBackClick: () -> Unit,
    onSaveClick: (HabitEntity) -> Unit
){

    var title by rememberSaveable { mutableStateOf("") }
    var selectedCategory by rememberSaveable { mutableStateOf(HabitCategory.HEALTH) }
    var selectedFrequency by rememberSaveable { mutableStateOf(HabitFrequency.DAILY) }
    var selectedDay by remember { mutableStateOf(DayOfWeek.MONDAY) }

    val isSaveEnabled = title.isNotBlank()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Создать привычку:",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Название") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Категория:")

        DropdownMenuBox(
            options = HabitCategory.values().toList(),
            selectedOption = selectedCategory,
            onOptionSelected = { selectedCategory = it },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Частота:")

        DropdownMenuBox(
            options = HabitFrequency.values().toList(),
            selectedOption = selectedFrequency,
            onOptionSelected = { selectedFrequency = it },
            modifier = Modifier.fillMaxWidth()
        )

        if (selectedFrequency == HabitFrequency.WEEKLY) {
            Spacer(modifier = Modifier.height(12.dp))

            DropdownMenuBox(
                options = DayOfWeek.values().toList(),
                selectedOption = selectedDay,
                onOptionSelected = { selectedDay = it },
                modifier = Modifier.fillMaxWidth(),
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedButton(onClick = onBackClick) {
                Text("Отмена")
            }

            Button(
                enabled = isSaveEnabled,
                onClick = {
                    val newHabit = HabitEntity(
                        id = 0L,
                        title = title.trim(),
                        isChecked = false,
                        category = selectedCategory,
                        frequency = selectedFrequency,
                        selectedDays = selectedDay
                    )
                    onSaveClick(newHabit)
                }
            ) {
                Text("Сохранить")
            }
        }
    }
}

@Composable
fun <T : Enum<T>> DropdownMenuBox(
    options: List<T>,
    selectedOption: T,
    onOptionSelected: (T) -> Unit,
    modifier: Modifier = Modifier,
    optionText: (T) -> String = { it.name }
) {
    var expanded by remember { mutableStateOf(false) }

    Box(modifier = modifier) {
        OutlinedButton(
            onClick = { expanded = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(optionText(selectedOption))
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(optionText(option)) },
                    onClick = {
                        onOptionSelected(option)
                        expanded = false
                    }
                )
            }
        }
    }
}