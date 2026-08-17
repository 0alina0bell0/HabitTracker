package com.example.habittracker.ui.theme.habitLlist

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.habittracker.data.HabitEntity
import com.example.habittracker.data.HabitFrequency
import java.time.DayOfWeek
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HabitItem(
    habit: HabitEntity,
    onCheckedChange: (HabitEntity, Boolean) -> Unit,
    onDelete: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val checked = isWeekActiveToday(habit) && isCompletedToday(habit)

            Checkbox(
                checked = checked,
                onCheckedChange = { isChecked ->
                    onCheckedChange(habit, isChecked)
                }
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(
                    text = habit.title,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "Категория: ${habit.category.name}",
                    style = MaterialTheme.typography.bodySmall
                )
                Text(
                    text = "Частота: ${habit.frequency.name}",
                    style = MaterialTheme.typography.bodySmall
                )
                if ( habit.frequency == HabitFrequency.WEEKLY){
                    Text(
                        text = "День недели: ${habit.selectedDays.name}",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            Box(
                modifier = Modifier
                    .padding(8.dp)
                    .fillMaxWidth(),
                contentAlignment = Alignment.CenterEnd
            ) {
                IconButton(onClick = onDelete) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = null
                    )
                }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
private fun isCompletedToday(habit: HabitEntity): Boolean {
    if (habit.completedAt == null) return false

    val zoneId = ZoneId.systemDefault()

    val completedDate = Instant
        .ofEpochMilli(habit.completedAt)
        .atZone(zoneId)
        .toLocalDate()

    val today = LocalDate.now(zoneId)

    return if (habit.frequency == HabitFrequency.MONTHLY){
        completedDate.month == today.month
    } else {
        completedDate == today
    }
}

@RequiresApi(Build.VERSION_CODES.O)
fun isWeekActiveToday(
    habit: HabitEntity
): Boolean {
    val today = LocalDate.now().dayOfWeek

    return when (habit.frequency) {
        HabitFrequency.DAILY -> true

        HabitFrequency.WEEKLY -> habit.selectedDays.name == today.name

        HabitFrequency.MONTHLY -> true
    }
}

