package com.example.habittracker.domain

import com.example.habittracker.data.HabitCategory
import com.example.habittracker.data.HabitFrequency

data class Habit(
    val id: Long,
    val title: String,
    val isChecked: Boolean,
    val category: HabitCategory,
    val frequency: HabitFrequency
)
