package com.example.model

enum class UserRole(val displayName: String, val level: Int) {
    SUPER_ADMIN("Super Admin", 5),
    PANEL_MEMBER("Panel Member", 4),
    TEAM_LEADER("Team Leader", 3),
    MEMBER("Member", 2),
    GUEST("Guest", 1);

    fun canManageUsers(): Boolean = this == SUPER_ADMIN
    fun canChangeRoles(): Boolean = this == SUPER_ADMIN
    fun canManageSettings(): Boolean = this == SUPER_ADMIN
    fun canViewAuditLogs(): Boolean = this == SUPER_ADMIN || this == PANEL_MEMBER

    fun canManageAnnouncements(): Boolean = this == SUPER_ADMIN || this == PANEL_MEMBER
    fun canManageEvents(): Boolean = this == SUPER_ADMIN || this == PANEL_MEMBER
    fun canManageLearningHub(): Boolean = this == SUPER_ADMIN || this == PANEL_MEMBER
    fun canManageCertificates(): Boolean = this == SUPER_ADMIN || this == PANEL_MEMBER
    fun canManageGallery(): Boolean = this == SUPER_ADMIN || this == PANEL_MEMBER

    fun canManageProject(projectLeaderId: String, currentUserId: String): Boolean {
        if (this == SUPER_ADMIN || this == PANEL_MEMBER) return true
        if (this == TEAM_LEADER && projectLeaderId == currentUserId) return true
        return false
    }

    fun canEditProfile(targetUserId: String, currentUserId: String): Boolean {
        if (this == SUPER_ADMIN) return true
        return targetUserId == currentUserId
    }

    fun canUploadContent(): Boolean = this != GUEST
}
