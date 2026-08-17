package com.example.habittracker.domain

import com.example.habittracker.data.HabitCategory
import com.example.habittracker.data.HabitFrequency
import java.time.DayOfWeek

data class Habit(
    val id: Long,
    val title: String,
    val isChecked: Boolean,
    val completedAt: Long,
    val category: HabitCategory,
    val frequency: HabitFrequency,
    val selectedDays: DayOfWeek
)
