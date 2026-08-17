package com.example.habittracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.DayOfWeek

@Entity(tableName = "habits")
data class HabitEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val isChecked: Boolean = false,
    val completedAt: Long? = null,
    val category: HabitCategory,
    val frequency: HabitFrequency,
    val selectedDays: DayOfWeek
)
