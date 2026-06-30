package com.example.habittracker.data

import androidx.compose.ui.graphics.Color
import androidx.room.TypeConverter

enum class HabitCategory(val displayName: String, val color: Color) {
    SPORT("Спорт", Color(0xFF81D4FA)),
    HEALTH("Здоровье", Color(0xFF81C784)),
    CLEANING("Уборка", Color(0xFFFFB74D)),
    DEVELOPMENT("Развитие", Color(0xFFBA68C8))
}

class HabitCategoryConverter {

    @TypeConverter
    fun fromCategory(category: HabitCategory): String {
        return category.name
    }

    @TypeConverter
    fun toCategory(name: String): HabitCategory {
        return HabitCategory.valueOf(name)
    }
}