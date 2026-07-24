package com.example.data

import com.example.model.*
import kotlinx.coroutines.flow.Flow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ClubRepository(private val db: AppDatabase) {

    suspend fun initializeSeedData() {
        if (db.userDao().getUserByEmail(ClubSeedData.SUPER_ADMIN_EMAIL) == null) {
            db.userDao().insertUsers(ClubSeedData.initialUsers)
            db.announcementDao().insertAnnouncements(ClubSeedData.initialAnnouncements)
            db.projectDao().insertProjects(ClubSeedData.initialProjects)
            db.eventDao().insertEvents(ClubSeedData.initialEvents)
            db.learningResourceDao().insertResources(ClubSeedData.initialResources)
            db.galleryDao().insertGalleryItems(ClubSeedData.initialGallery)
            db.certificateDao().insertCertificates(ClubSeedData.initialCertificates)
            db.activityLogDao().insertLogs(ClubSeedData.initialLogs)
        }
    }

    // --- Users ---
    fun getAllUsers(): Flow<List<User>> = db.userDao().getAllUsersFlow()
    
    suspend fun updateUserRole(userId: String, newRole: UserRole, adminEmail: String) {
        db.userDao().updateUserRole(userId, newRole)
        logActivity(
            userEmail = adminEmail,
            userRole = UserRole.SUPER_ADMIN.name,
            action = "Role Updated",
            details = "User $userId role changed to ${newRole.displayName}."
        )
    }

    suspend fun deleteUser(user: User, adminEmail: String) {
        db.userDao().deleteUser(user)
        logActivity(
            userEmail = adminEmail,
            userRole = UserRole.SUPER_ADMIN.name,
            action = "User Deleted",
            details = "User ${user.name} (${user.email}) removed from system."
        )
    }

    // --- Announcements ---
    fun getAllAnnouncements(): Flow<List<Announcement>> = db.announcementDao().getAllAnnouncementsFlow()

    suspend fun addAnnouncement(announcement: Announcement, actorEmail: String, actorRole: String) {
        db.announcementDao().insertAnnouncement(announcement)
        logActivity(actorEmail, actorRole, "Announcement Posted", "Title: ${announcement.title}")
    }

    suspend fun deleteAnnouncement(announcement: Announcement, actorEmail: String, actorRole: String) {
        db.announcementDao().deleteAnnouncement(announcement)
        logActivity(actorEmail, actorRole, "Announcement Deleted", "Title: ${announcement.title}")
    }

    // --- Projects ---
    fun getAllProjects(): Flow<List<Project>> = db.projectDao().getAllProjectsFlow()

    suspend fun addOrUpdateProject(project: Project, actorEmail: String, actorRole: String) {
        db.projectDao().insertProject(project)
        logActivity(actorEmail, actorRole, "Project Saved", "Project: ${project.title} (${project.progressPercentage}%)")
    }

    suspend fun deleteProject(project: Project, actorEmail: String, actorRole: String) {
        db.projectDao().deleteProject(project)
        logActivity(actorEmail, actorRole, "Project Deleted", "Project: ${project.title}")
    }

    // --- Events & Attendance ---
    fun getAllEvents(): Flow<List<Event>> = db.eventDao().getAllEventsFlow()

    suspend fun addOrUpdateEvent(event: Event, actorEmail: String, actorRole: String) {
        db.eventDao().insertEvent(event)
        logActivity(actorEmail, actorRole, "Event Saved", "Event: ${event.title}")
    }

    suspend fun deleteEvent(event: Event, actorEmail: String, actorRole: String) {
        db.eventDao().deleteEvent(event)
        logActivity(actorEmail, actorRole, "Event Deleted", "Event: ${event.title}")
    }

    fun getAllAttendance(): Flow<List<AttendanceRecord>> = db.attendanceDao().getAllAttendanceFlow()

    suspend fun checkInAttendance(eventId: String, eventTitle: String, user: User): Boolean {
        val record = AttendanceRecord(
            id = "att_" + System.currentTimeMillis(),
            eventId = eventId,
            eventTitle = eventTitle,
            userEmail = user.email,
            userName = user.name,
            checkInTime = getCurrentTimestamp()
        )
        db.attendanceDao().insertAttendance(record)
        logActivity(user.email, user.role.name, "Event Attendance Check-in", "Checked in for: $eventTitle")
        return true
    }

    // --- Learning Hub ---
    fun getAllLearningResources(): Flow<List<LearningResource>> = db.learningResourceDao().getAllResourcesFlow()

    suspend fun addLearningResource(resource: LearningResource, actorEmail: String, actorRole: String) {
        db.learningResourceDao().insertResource(resource)
        logActivity(actorEmail, actorRole, "Resource Added", "Subject: ${resource.subject} - ${resource.title}")
    }

    suspend fun deleteLearningResource(resource: LearningResource, actorEmail: String, actorRole: String) {
        db.learningResourceDao().deleteResource(resource)
        logActivity(actorEmail, actorRole, "Resource Deleted", "Title: ${resource.title}")
    }

    // --- Gallery ---
    fun getAllGalleryItems(): Flow<List<GalleryItem>> = db.galleryDao().getAllGalleryItemsFlow()

    suspend fun addGalleryItem(item: GalleryItem, actorEmail: String, actorRole: String) {
        db.galleryDao().insertGalleryItem(item)
        logActivity(actorEmail, actorRole, "Gallery Photo Uploaded", "Title: ${item.title}")
    }

    suspend fun deleteGalleryItem(item: GalleryItem, actorEmail: String, actorRole: String) {
        db.galleryDao().deleteGalleryItem(item)
        logActivity(actorEmail, actorRole, "Gallery Photo Deleted", "Title: ${item.title}")
    }

    // --- Certificates ---
    fun getAllCertificates(): Flow<List<Certificate>> = db.certificateDao().getAllCertificatesFlow()

    suspend fun issueCertificate(certificate: Certificate, actorEmail: String, actorRole: String) {
        db.certificateDao().insertCertificate(certificate)
        logActivity(actorEmail, actorRole, "Certificate Issued", "Recipient: ${certificate.recipientName}, Title: ${certificate.title}")
    }

    // --- Activity Logs ---
    fun getActivityLogs(): Flow<List<ActivityLog>> = db.activityLogDao().getAllLogsFlow()

    private suspend fun logActivity(userEmail: String, userRole: String, action: String, details: String) {
        val log = ActivityLog(
            id = "log_" + System.currentTimeMillis(),
            userEmail = userEmail,
            userRole = userRole,
            action = action,
            details = details,
            timestamp = getCurrentTimestamp()
        )
        db.activityLogDao().insertLog(log)
    }

    private fun getCurrentTimestamp(): String {
        return SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date())
    }
}
