package com.example

import com.example.data.ClubSeedData
import com.example.model.UserRole
import org.junit.Assert.*
import org.junit.Test

class RolePermissionsUnitTest {

    @Test
    fun superAdmin_hasFullPermissions() {
        val role = UserRole.SUPER_ADMIN
        assertTrue(role.canManageUsers())
        assertTrue(role.canChangeRoles())
        assertTrue(role.canManageSettings())
        assertTrue(role.canViewAuditLogs())
        assertTrue(role.canManageAnnouncements())
        assertTrue(role.canManageEvents())
        assertTrue(role.canManageLearningHub())
        assertTrue(role.canManageCertificates())
        assertTrue(role.canManageGallery())
        assertTrue(role.canManageProject("leader_1", "admin_1"))
        assertTrue(role.canEditProfile("user_2", "admin_1"))
        assertTrue(role.canUploadContent())
    }

    @Test
    fun panelMember_permissionsVerified() {
        val role = UserRole.PANEL_MEMBER
        assertFalse(role.canManageUsers())
        assertFalse(role.canChangeRoles())
        assertTrue(role.canViewAuditLogs())
        assertTrue(role.canManageAnnouncements())
        assertTrue(role.canManageEvents())
        assertTrue(role.canManageLearningHub())
        assertTrue(role.canManageCertificates())
        assertTrue(role.canManageGallery())
        assertTrue(role.canUploadContent())
    }

    @Test
    fun teamLeader_canOnlyManageOwnProject() {
        val role = UserRole.TEAM_LEADER
        val leaderId = "leader_123"
        assertTrue(role.canManageProject(leaderId, leaderId))
        assertFalse(role.canManageProject("other_leader", leaderId))
        assertFalse(role.canChangeRoles())
    }

    @Test
    fun member_cannotManageAdminFeatures() {
        val role = UserRole.MEMBER
        assertFalse(role.canManageAnnouncements())
        assertFalse(role.canManageEvents())
        assertFalse(role.canManageCertificates())
        assertTrue(role.canUploadContent())
        assertTrue(role.canEditProfile("user_1", "user_1"))
        assertFalse(role.canEditProfile("user_2", "user_1"))
    }

    @Test
    fun guest_isReadOnly() {
        val role = UserRole.GUEST
        assertFalse(role.canUploadContent())
        assertFalse(role.canManageAnnouncements())
        assertFalse(role.canManageEvents())
        assertFalse(role.canViewAuditLogs())
    }

    @Test
    fun superAdminEmail_isConfiguredCorrectly() {
        assertEquals("khondokerrazia0@gmail.com", ClubSeedData.SUPER_ADMIN_EMAIL)
        assertTrue(ClubSeedData.SUPER_ADMIN_EMAILS.contains("khondokerrazia0@gmail.com"))
        assertTrue(ClubSeedData.SUPER_ADMIN_EMAILS.contains("shamsuddin@nhmsc.edu"))
        assertTrue(ClubSeedData.SUPER_ADMIN_EMAILS.contains("nusrat.admin@nhmsc.org"))
    }
}
