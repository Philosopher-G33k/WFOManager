package com.ishanmalviya.wfomanager.data.models

import kotlinx.serialization.Serializable

@Serializable
data class WeeklySchedule(
    val userId: String = "",
    val weekId: String = "", // Format: "2025-W03" (year-week)
    val monday: Boolean = false,
    val tuesday: Boolean = false,
    val wednesday: Boolean = false,
    val thursday: Boolean = false,
    val friday: Boolean = false,
    val updatedAt: Long = 0L
) {
    fun getOfficeDaysCount(): Int {
        return listOf(monday, tuesday, wednesday, thursday, friday).count { it }
    }
    
    fun isValidSchedule(): Boolean {
        return getOfficeDaysCount() <= 2
    }
}

@Serializable
data class DaySchedule(
    val date: String, // Format: "2025-01-22"
    val isOfficeDay: Boolean,
    val userName: String,
    val userId: String
)
