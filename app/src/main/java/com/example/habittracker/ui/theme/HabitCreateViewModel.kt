package com.example.habittracker.ui.theme

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.habittracker.data.HabitFrequency
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import java.time.DayOfWeek

@HiltViewModel
class HabitCreateViewModel @Inject constructor() : ViewModel(){

    var frequency by mutableStateOf(HabitFrequency.DAILY)
        private set

    var selectedDays by mutableStateOf<Set<DayOfWeek>>(emptySet())
        private set

}