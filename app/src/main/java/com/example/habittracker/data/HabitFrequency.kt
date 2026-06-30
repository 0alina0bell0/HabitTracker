package com.example.habittracker.data

import androidx.room.TypeConverter

enum class HabitFrequency {
    DAILY,
    WEEKLY,
    MONTHLY
}

class HabitFrequencyConverter {

    @TypeConverter
    fun fromHabitFrequency(frequency: HabitFrequency): String {
        return frequency.name
    }

    @TypeConverter
    fun toHabitFrequency(name: String): HabitFrequency {
        return HabitFrequency.valueOf(name)
    }
}