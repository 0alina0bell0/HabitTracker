package com.example.habittracker.data

import androidx.room.TypeConverter
import java.time.DayOfWeek

class SelectedDaysConvert {

    @TypeConverter
    fun fromSelectedDays(selectedDays: DayOfWeek): String {
        return selectedDays.name
    }

    @TypeConverter
    fun toSelectedDays(name: String): DayOfWeek {
        return DayOfWeek.valueOf(name)
    }
}