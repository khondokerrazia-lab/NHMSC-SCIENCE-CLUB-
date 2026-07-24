package com.example.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "activity_logs")
data class ActivityLog(
    @PrimaryKey val id: String,
    val userEmail: String,
    val userRole: String,
    val action: String, // e.g., "Role Changed", "Event Created", "Project Updated", "User Registered"
    val details: String,
    val timestamp: String
)
