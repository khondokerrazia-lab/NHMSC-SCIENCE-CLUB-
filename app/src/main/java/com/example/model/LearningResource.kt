package com.example.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "learning_resources")
data class LearningResource(
    @PrimaryKey val id: String,
    val title: String,
    val subject: String, // Physics, Chemistry, Biology, Astronomy, Robotics, CS, Math
    val resourceType: String, // PDF Document, Video Lecture, Experiment Guide, Research Paper
    val linkUrl: String,
    val description: String,
    val uploaderName: String,
    val dateAdded: String
)
