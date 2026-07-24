package com.example.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey val id: String,
    val name: String,
    val email: String,
    val role: UserRole,
    val department: String = "Science Club",
    val phone: String = "",
    val bio: String = "",
    val avatarUrl: String = "",
    val joinedDate: String = "2026-01-15",
    val isActive: Boolean = true
)
