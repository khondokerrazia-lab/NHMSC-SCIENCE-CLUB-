package com.example.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "announcements")
data class Announcement(
    @PrimaryKey val id: String,
    val title: String,
    val content: String,
    val category: String, // General, Urgent, Event, Competition, Workshop
    val authorName: String,
    val authorRole: String,
    val timestamp: String,
    val isUrgent: Boolean = false
)
