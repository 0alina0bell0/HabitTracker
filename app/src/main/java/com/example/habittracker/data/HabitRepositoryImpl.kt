package com.example.habittracker.data

import com.example.habittracker.domain.Habit
import com.example.habittracker.domain.HabitRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

class HabitRepositoryImpl @Inject constructor(
    private val habitDao: HabitDao
) : HabitRepository {

    override fun observeHabits(): Flow<List<HabitEntity>> {
        return habitDao.observeHabits()
    }

    override suspend fun updateHabit(habit: HabitEntity) {
        habitDao.updateHabit(habit)
    }

    override suspend fun addHabit(habit: HabitEntity) {
        habitDao.addHabit(habit)
    }

    override suspend fun deleteHabit(habitId: HabitEntity) {
        habitDao.deleteHabit(habitId)
    }
}
