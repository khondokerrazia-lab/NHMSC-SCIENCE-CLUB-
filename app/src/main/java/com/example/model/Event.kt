package com.example.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "events")
data class Event(
    @PrimaryKey val id: String,
    val title: String,
    val description: String,
    val date: String,
    val time: String,
    val venue: String,
    val category: String, // Workshop, Science Fair, Meeting, Guest Lecture
    val rsvpCount: Int,
    val isUpcoming: Boolean = true,
    val passcode: String = "NHMSC2026"
)
