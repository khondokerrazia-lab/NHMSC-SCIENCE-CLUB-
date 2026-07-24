package com.example.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "gallery")
data class GalleryItem(
    @PrimaryKey val id: String,
    val title: String,
    val category: String, // Science Fair, Lab Experiments, Field Trips, Olympiad
    val imageUrl: String,
    val description: String,
    val date: String
)
