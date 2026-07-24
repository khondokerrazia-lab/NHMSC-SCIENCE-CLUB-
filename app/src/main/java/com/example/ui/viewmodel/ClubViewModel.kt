package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppDatabase
import com.example.data.AuthRepository
import com.example.data.ClubRepository
import com.example.model.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ClubViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    val clubRepository = ClubRepository(db)
    val authRepository = AuthRepository(db)

    // Current User & Role State
    val currentUser: StateFlow<User?> = authRepository.currentUser

    // UI Dark Theme Preference
    private val _isDarkTheme = MutableStateFlow(false)
    val isDarkTheme: StateFlow<Boolean> = _isDarkTheme.asStateFlow()

    // Notification Toast / Snack Messages
    private val _userMessage = MutableStateFlow<String?>(null)
    val userMessage: StateFlow<String?> = _userMessage.asStateFlow()

    // Active Tab Route
    private val _currentRoute = MutableStateFlow("splash")
    val currentRoute: StateFlow<String> = _currentRoute.asStateFlow()

    // Data Streams from Repository
    val usersList: StateFlow<List<User>> = clubRepository.getAllUsers()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val announcementsList: StateFlow<List<Announcement>> = clubRepository.getAllAnnouncements()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val projectsList: StateFlow<List<Project>> = clubRepository.getAllProjects()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val eventsList: StateFlow<List<Event>> = clubRepository.getAllEvents()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val resourcesList: StateFlow<List<LearningResource>> = clubRepository.getAllLearningResources()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val galleryList: StateFlow<List<GalleryItem>> = clubRepository.getAllGalleryItems()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val certificatesList: StateFlow<List<Certificate>> = clubRepository.getAllCertificates()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val attendanceList: StateFlow<List<AttendanceRecord>> = clubRepository.getAllAttendance()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val activityLogs: StateFlow<List<ActivityLog>> = clubRepository.getActivityLogs()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        viewModelScope.launch {
            clubRepository.initializeSeedData()
        }
    }

    fun navigateTo(route: String) {
        _currentRoute.value = route
    }

    fun toggleTheme() {
        _isDarkTheme.value = !_isDarkTheme.value
    }

    fun clearUserMessage() {
        _userMessage.value = null
    }

    fun showMessage(msg: String) {
        _userMessage.value = msg
    }

    // Role Quick Switcher for Testing/Demoing
    fun switchRole(role: UserRole) {
        viewModelScope.launch {
            authRepository.loginAsRole(role)
            showMessage("Switched view mode to: ${role.displayName}")
        }
    }

    fun loginWithEmail(email: String, name: String) {
        viewModelScope.launch {
            val user = authRepository.loginWithEmail(email, name)
            showMessage("Welcome back, ${user.name} (${user.role.displayName})!")
            _currentRoute.value = "dashboard"
        }
    }

    fun logout() {
        authRepository.logout()
        showMessage("Logged out. Continuing as Guest.")
        _currentRoute.value = "dashboard"
    }

    fun updateUserRole(userId: String, newRole: UserRole) {
        val actor = currentUser.value ?: return
        if (!actor.role.canChangeRoles()) {
            showMessage("Permission Denied: Only Super Admin can change user roles.")
            return
        }
        val targetUser = usersList.value.find { it.id == userId }
        if (targetUser != null && targetUser.role == UserRole.GUEST && newRole == UserRole.SUPER_ADMIN) {
            showMessage("Permission Denied: Guest accounts cannot be assigned Super Admin role.")
            return
        }
        if (newRole == UserRole.SUPER_ADMIN) {
            val currentSuperAdmins = usersList.value.count { it.role == UserRole.SUPER_ADMIN && it.id != userId }
            if (currentSuperAdmins >= 3) {
                showMessage("Limit Reached: Only 3 people can hold the Super Admin role.")
                return
            }
        }
        viewModelScope.launch {
            clubRepository.updateUserRole(userId, newRole, actor.email)
            showMessage("User role updated to ${newRole.displayName}.")
        }
    }

    fun deleteUser(user: User) {
        val actor = currentUser.value ?: return
        if (!actor.role.canManageUsers()) {
            showMessage("Permission Denied: Only Super Admin can delete users.")
            return
        }
        viewModelScope.launch {
            clubRepository.deleteUser(user, actor.email)
            showMessage("User ${user.name} deleted.")
        }
    }

    fun postAnnouncement(title: String, content: String, category: String, isUrgent: Boolean) {
        val actor = currentUser.value ?: return
        if (!actor.role.canManageAnnouncements()) {
            showMessage("Permission Denied: Only Admins or Panel Members can post announcements.")
            return
        }
        val ann = Announcement(
            id = "ann_" + System.currentTimeMillis(),
            title = title,
            content = content,
            category = category,
            authorName = actor.name,
            authorRole = actor.role.displayName,
            timestamp = java.text.SimpleDateFormat("yyyy-MM-dd hh:mm a", java.util.Locale.getDefault()).format(java.util.Date()),
            isUrgent = isUrgent
        )
        viewModelScope.launch {
            clubRepository.addAnnouncement(ann, actor.email, actor.role.name)
            showMessage("Announcement posted successfully!")
        }
    }

    fun deleteAnnouncement(announcement: Announcement) {
        val actor = currentUser.value ?: return
        if (!actor.role.canManageAnnouncements()) {
            showMessage("Permission Denied.")
            return
        }
        viewModelScope.launch {
            clubRepository.deleteAnnouncement(announcement, actor.email, actor.role.name)
            showMessage("Announcement removed.")
        }
    }

    fun saveProject(
        id: String?,
        title: String,
        description: String,
        teamLeaderId: String,
        teamLeaderName: String,
        progress: Int,
        status: String,
        members: String,
        tags: String
    ) {
        val actor = currentUser.value ?: return
        val projId = id ?: ("proj_" + System.currentTimeMillis())
        val isEditing = id != null
        
        if (isEditing) {
            val canEdit = actor.role.canManageProject(teamLeaderId, actor.id)
            if (!canEdit) {
                showMessage("Permission Denied: Team Leaders can only manage their assigned project.")
                return
            }
        } else {
            if (!actor.role.canUploadContent()) {
                showMessage("Permission Denied.")
                return
            }
        }

        val project = Project(
            id = projId,
            title = title,
            description = description,
            teamLeaderId = teamLeaderId,
            teamLeaderName = teamLeaderName,
            progressPercentage = progress,
            status = status,
            memberNamesJson = members,
            tags = tags,
            fileUrlsJson = "https://nhmsc-scienceclub.org/files/project_doc.pdf",
            imageUrl = "https://picsum.photos/seed/${title.hashCode()}/600/400",
            lastUpdated = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(java.util.Date())
        )

        viewModelScope.launch {
            clubRepository.addOrUpdateProject(project, actor.email, actor.role.name)
            showMessage("Project saved successfully!")
        }
    }

    fun updateProjectProgress(project: Project, newProgress: Int) {
        val actor = currentUser.value ?: return
        if (!actor.role.canManageProject(project.teamLeaderId, actor.id)) {
            showMessage("Permission Denied: You cannot update this project.")
            return
        }
        val updated = project.copy(
            progressPercentage = newProgress,
            lastUpdated = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(java.util.Date())
        )
        viewModelScope.launch {
            clubRepository.addOrUpdateProject(updated, actor.email, actor.role.name)
            showMessage("Progress updated to $newProgress%")
        }
    }

    fun deleteProject(project: Project) {
        val actor = currentUser.value ?: return
        if (!actor.role.canManageProject(project.teamLeaderId, actor.id)) {
            showMessage("Permission Denied.")
            return
        }
        viewModelScope.launch {
            clubRepository.deleteProject(project, actor.email, actor.role.name)
            showMessage("Project deleted.")
        }
    }

    fun saveEvent(title: String, description: String, date: String, time: String, venue: String, category: String, passcode: String) {
        val actor = currentUser.value ?: return
        if (!actor.role.canManageEvents()) {
            showMessage("Permission Denied: Only Admins or Panel Members can schedule events.")
            return
        }
        val event = Event(
            id = "evt_" + System.currentTimeMillis(),
            title = title,
            description = description,
            date = date,
            time = time,
            venue = venue,
            category = category,
            rsvpCount = 1,
            isUpcoming = true,
            passcode = passcode.ifBlank { "NHMSC2026" }
        )
        viewModelScope.launch {
            clubRepository.addOrUpdateEvent(event, actor.email, actor.role.name)
            showMessage("Event created successfully!")
        }
    }

    fun checkInEventAttendance(event: Event, enteredPasscode: String) {
        val actor = currentUser.value ?: return
        if (enteredPasscode.trim() != event.passcode) {
            showMessage("Invalid Event Passcode! Please check with event hosts.")
            return
        }
        viewModelScope.launch {
            clubRepository.checkInAttendance(event.id, event.title, actor)
            showMessage("Checked in successfully for ${event.title}!")
        }
    }

    fun saveLearningResource(title: String, subject: String, resourceType: String, linkUrl: String, description: String) {
        val actor = currentUser.value ?: return
        if (!actor.role.canManageLearningHub()) {
            showMessage("Permission Denied: Panel Members and Admins can add learning materials.")
            return
        }
        val res = LearningResource(
            id = "res_" + System.currentTimeMillis(),
            title = title,
            subject = subject,
            resourceType = resourceType,
            linkUrl = linkUrl.ifBlank { "https://nhmsc-scienceclub.org/resources" },
            description = description,
            uploaderName = actor.name,
            dateAdded = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(java.util.Date())
        )
        viewModelScope.launch {
            clubRepository.addLearningResource(res, actor.email, actor.role.name)
            showMessage("Learning Resource published!")
        }
    }

    fun saveGalleryPhoto(title: String, category: String, imageUrl: String, description: String) {
        val actor = currentUser.value ?: return
        if (!actor.role.canManageGallery()) {
            showMessage("Permission Denied.")
            return
        }
        val item = GalleryItem(
            id = "gal_" + System.currentTimeMillis(),
            title = title,
            category = category,
            imageUrl = imageUrl.ifBlank { "https://picsum.photos/seed/${title.hashCode()}/800/600" },
            description = description,
            date = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(java.util.Date())
        )
        viewModelScope.launch {
            clubRepository.addGalleryItem(item, actor.email, actor.role.name)
            showMessage("Gallery photo uploaded!")
        }
    }

    fun issueCertificate(recipientName: String, recipientEmail: String, certTitle: String, certType: String) {
        val actor = currentUser.value ?: return
        if (!actor.role.canManageCertificates()) {
            showMessage("Permission Denied.")
            return
        }
        val code = "NHMSC-2026-" + (100..999).random()
        val cert = Certificate(
            id = "cert_" + System.currentTimeMillis(),
            title = certTitle,
            recipientName = recipientName,
            recipientEmail = recipientEmail,
            certificateType = certType,
            certificateCode = code,
            issueDate = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(java.util.Date()),
            issuerName = "NHMSC Science Club Panel (" + actor.name + ")"
        )
        viewModelScope.launch {
            clubRepository.issueCertificate(cert, actor.email, actor.role.name)
            showMessage("Certificate issued to $recipientName! Code: $code")
        }
    }

    fun updateProfile(name: String, department: String, phone: String, bio: String) {
        viewModelScope.launch {
            authRepository.updateCurrentUserProfile(name, department, phone, bio)
            showMessage("Profile updated successfully!")
        }
    }
}
