package com.example.habittracker.ui.theme

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habittracker.data.AppDatabase_Impl
import com.example.habittracker.data.HabitCategory
import com.example.habittracker.data.HabitDao_Impl
import com.example.habittracker.data.HabitEntity
import com.example.habittracker.data.HabitFrequency
import com.example.habittracker.data.HabitRepositoryImpl
import com.example.habittracker.domain.Habit
import com.example.habittracker.domain.HabitRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class HabitListViewModel @Inject constructor(
    private val repository: HabitRepositoryImpl
) : ViewModel() {


    val allHabits: StateFlow<List<HabitEntity>> =
        repository.observeHabits()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Companion.WhileSubscribed(5000),
                initialValue = emptyList()
            )

    fun addHabit(habit: HabitEntity) {
        viewModelScope.launch {
            repository.addHabit(habit)
        }
    }

//    fun updateHabit(habit: HabitEntity, isChecked: Boolean) {
//        viewModelScope.launch {
//            repository.updateHabit(habit.copy(isChecked = isChecked))
//        }
//    }

    fun deleteHabit(habitId: HabitEntity) {
        viewModelScope.launch {
            repository.deleteHabit(habitId)
        }
    }

    fun updateHabit(habit: HabitEntity, isChecked: Boolean) {
        viewModelScope.launch {
            val updatedHabit = habit.copy(
                completedAt = if (isChecked) {
                    System.currentTimeMillis()
                } else {
                    null
                }
            )
            repository.updateHabit(updatedHabit)
        }
    }
}
