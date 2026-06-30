package com.example.habittracker.domain

import com.example.habittracker.data.HabitEntity
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

interface HabitRepository {
    fun observeHabits(): Flow<List<HabitEntity>>

    suspend fun updateHabit(habit: HabitEntity)
    suspend fun addHabit(habit: HabitEntity)
    suspend fun deleteHabit(habitId: HabitEntity)
}
