package com.example.data

import android.content.Context
import com.example.model.User
import com.example.model.UserRole
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AuthRepository(private val db: AppDatabase) {

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()

    init {
        // Default login as Super Admin for demonstration/testing
        val superAdmin = ClubSeedData.initialUsers.first { it.email == ClubSeedData.SUPER_ADMIN_EMAIL }
        _currentUser.value = superAdmin
    }

    suspend fun loginWithEmail(email: String, name: String = ""): User {
        val cleanEmail = email.trim().lowercase()
        var user = db.userDao().getUserByEmail(cleanEmail)
        
        if (user == null) {
            // Check if Super Admin email
            val role = if (ClubSeedData.SUPER_ADMIN_EMAILS.any { it.equals(cleanEmail, ignoreCase = true) }) {
                UserRole.SUPER_ADMIN
            } else {
                UserRole.MEMBER
            }
            
            val userName = name.ifBlank { cleanEmail.substringBefore("@").replace(".", " ").capitalizeWords() }
            user = User(
                id = "u_" + System.currentTimeMillis(),
                name = userName,
                email = cleanEmail,
                role = role,
                department = if (role == UserRole.SUPER_ADMIN) "Science Club Admin" else "Member",
                joinedDate = "2026-07-24"
            )
            db.userDao().insertUser(user)
            db.activityLogDao().insertLog(
                com.example.model.ActivityLog(
                    id = "log_" + System.currentTimeMillis(),
                    userEmail = cleanEmail,
                    userRole = role.name,
                    action = "User Registered",
                    details = "New account created via login.",
                    timestamp = java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(java.util.Date())
                )
            )
        }
        
        _currentUser.value = user
        return user
    }

    suspend fun loginAsRole(role: UserRole) {
        val sampleUser = when (role) {
            UserRole.SUPER_ADMIN -> ClubSeedData.initialUsers.first { it.role == UserRole.SUPER_ADMIN }
            UserRole.PANEL_MEMBER -> ClubSeedData.initialUsers.first { it.role == UserRole.PANEL_MEMBER }
            UserRole.TEAM_LEADER -> ClubSeedData.initialUsers.first { it.role == UserRole.TEAM_LEADER }
            UserRole.MEMBER -> ClubSeedData.initialUsers.first { it.role == UserRole.MEMBER }
            UserRole.GUEST -> ClubSeedData.initialUsers.first { it.role == UserRole.GUEST }
        }
        
        var dbUser = db.userDao().getUserByEmail(sampleUser.email)
        if (dbUser == null) {
            db.userDao().insertUser(sampleUser)
            dbUser = sampleUser
        }
        _currentUser.value = dbUser
    }

    fun logout() {
        // Switch to Guest mode on logout
        val guestUser = ClubSeedData.initialUsers.first { it.role == UserRole.GUEST }
        _currentUser.value = guestUser
    }

    suspend fun updateCurrentUserProfile(name: String, department: String, phone: String, bio: String) {
        val current = _currentUser.value ?: return
        val updated = current.copy(
            name = name,
            department = department,
            phone = phone,
            bio = bio
        )
        db.userDao().insertUser(updated)
        _currentUser.value = updated
    }

    private fun String.capitalizeWords(): String {
        return split(" ").joinToString(" ") { it.replaceFirstChar { char -> if (char.isLowerCase()) char.titlecase() else char.toString() } }
    }
}
