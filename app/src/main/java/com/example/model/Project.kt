package com.example.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "projects")
data class Project(
    @PrimaryKey val id: String,
    val title: String,
    val description: String,
    val teamLeaderId: String,
    val teamLeaderName: String,
    val progressPercentage: Int, // 0 - 100
    val status: String, // Proposed, In Progress, Completed
    val memberNamesJson: String, // Comma separated or JSON string
    val tags: String, // Physics, Robotics, AI, etc.
    val fileUrlsJson: String = "",
    val imageUrl: String = "",
    val lastUpdated: String
)
