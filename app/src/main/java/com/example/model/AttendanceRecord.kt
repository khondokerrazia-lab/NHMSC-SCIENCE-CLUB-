package com.example.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "attendance")
data class AttendanceRecord(
    @PrimaryKey val id: String,
    val eventId: String,
    val eventTitle: String,
    val userEmail: String,
    val userName: String,
    val checkInTime: String,
    val status: String = "PRESENT" // PRESENT, LATE
)
