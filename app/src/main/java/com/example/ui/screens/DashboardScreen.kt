package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.UserRole
import com.example.ui.theme.*
import com.example.ui.viewmodel.ClubViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    viewModel: ClubViewModel,
    onNavigate: (String) -> Unit
) {
    val currentUser by viewModel.currentUser.collectAsState()
    val users by viewModel.usersList.collectAsState()
    val projects by viewModel.projectsList.collectAsState()
    val events by viewModel.eventsList.collectAsState()
    val announcements by viewModel.announcementsList.collectAsState()
    val resources by viewModel.resourcesList.collectAsState()
    val certificates by viewModel.certificatesList.collectAsState()
    val attendance by viewModel.attendanceList.collectAsState()
    val logs by viewModel.activityLogs.collectAsState()
    val isDark by viewModel.isDarkTheme.collectAsState()

    var showRoleMenu by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(id = R.drawable.science_club_logo_1784916752001),
                            contentDescription = null,
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "NHMSC Science Club",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Admin & Member Portal",
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.toggleTheme() }) {
                        Icon(
                            imageVector = if (isDark) Icons.Default.LightMode else Icons.Default.DarkMode,
                            contentDescription = "Toggle Theme"
                        )
                    }

                    // Role Chip & Switcher
                    val userRole = currentUser?.role ?: UserRole.GUEST
                    AssistChip(
                        onClick = { showRoleMenu = true },
                        label = { Text(userRole.displayName, fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                        leadingIcon = {
                            Icon(
                                imageVector = when(userRole) {
                                    UserRole.SUPER_ADMIN -> Icons.Default.AdminPanelSettings
                                    UserRole.PANEL_MEMBER -> Icons.Default.SupervisorAccount
                                    UserRole.TEAM_LEADER -> Icons.Default.Badge
                                    UserRole.MEMBER -> Icons.Default.Person
                                    UserRole.GUEST -> Icons.Default.Visibility
                                },
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = when(userRole) {
                                UserRole.SUPER_ADMIN -> Color(0xFFFEE2E2)
                                UserRole.PANEL_MEMBER -> Color(0xFFF3E8FF)
                                UserRole.TEAM_LEADER -> Color(0xFFE0F2FE)
                                UserRole.MEMBER -> Color(0xFFD1FAE5)
                                UserRole.GUEST -> Color(0xFFF3F4F6)
                            },
                            labelColor = when(userRole) {
                                UserRole.SUPER_ADMIN -> Color(0xFF991B1B)
                                UserRole.PANEL_MEMBER -> Color(0xFF6B21A8)
                                UserRole.TEAM_LEADER -> Color(0xFF075985)
                                UserRole.MEMBER -> Color(0xFF065F46)
                                UserRole.GUEST -> Color(0xFF374151)
                            }
                        )
                    )

                    DropdownMenu(
                        expanded = showRoleMenu,
                        onDismissRequest = { showRoleMenu = false }
                    ) {
                        Text(
                            text = "Switch Role View:",
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        UserRole.values().forEach { r ->
                            DropdownMenuItem(
                                text = { Text(r.displayName) },
                                onClick = {
                                    viewModel.switchRole(r)
                                    showRoleMenu = false
                                },
                                leadingIcon = {
                                    if (r == userRole) Icon(Icons.Default.Check, contentDescription = null)
                                }
                            )
                        }
                    }

                    IconButton(onClick = { onNavigate("profile") }) {
                        Icon(Icons.Default.AccountCircle, contentDescription = "Profile")
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(4.dp))
                // Welcome Card
                val role = currentUser?.role ?: UserRole.GUEST
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = ScienceBluePrimary)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Welcome, ${currentUser?.name ?: "Guest"}!",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                                Text(
                                    text = "Role: ${role.displayName} • ${currentUser?.department ?: "NHMSC Science Club"}",
                                    fontSize = 12.sp,
                                    color = Color.White.copy(alpha = 0.85f)
                                )
                            }
                            IconButton(onClick = { onNavigate("docs") }) {
                                Icon(
                                    Icons.Default.MenuBook,
                                    contentDescription = "Docs & Manuals",
                                    tint = Color.White
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Surface(
                            color = Color.White.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = when(role) {
                                    UserRole.SUPER_ADMIN -> "👑 Full Admin Access: Manage users, roles, announcements, projects, resources, logs & certificates."
                                    UserRole.PANEL_MEMBER -> "🧑🏫 Panel Member Access: Create announcements, manage projects, events & upload learning resources."
                                    UserRole.TEAM_LEADER -> "👨🔬 Team Leader Access: Update assigned project progress, team members & project files."
                                    UserRole.MEMBER -> "👩🎓 Member Access: View announcements, join projects, view events, learning materials & achievements."
                                    UserRole.GUEST -> "👀 Guest Access: View public science club announcements, events & resources."
                                },
                                fontSize = 11.sp,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }

            // Key Statistics Counter Grid
            item {
                Text(
                    text = "Club Overview & Live Statistics",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    StatCard("Members", users.size.toString(), Icons.Default.Group, Color(0xFF0284C7), Modifier.weight(1f)) { onNavigate("users") }
                    StatCard("Projects", projects.size.toString(), Icons.Default.Engineering, Color(0xFF7C3AED), Modifier.weight(1f)) { onNavigate("projects") }
                    StatCard("Events", events.size.toString(), Icons.Default.Event, Color(0xFF059669), Modifier.weight(1f)) { onNavigate("events") }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    StatCard("Resources", resources.size.toString(), Icons.Default.School, Color(0xFFD97706), Modifier.weight(1f)) { onNavigate("resources") }
                    StatCard("Certificates", certificates.size.toString(), Icons.Default.WorkspacePremium, Color(0xFFDC2626), Modifier.weight(1f)) { onNavigate("certificates") }
                    StatCard("Attendance", attendance.size.toString(), Icons.Default.HowToReg, Color(0xFF2563EB), Modifier.weight(1f)) { onNavigate("attendance") }
                }
            }

            // Urgent Announcement Banner Ticker
            val urgentAnn = announcements.firstOrNull { it.isUrgent } ?: announcements.firstOrNull()
            if (urgentAnn != null) {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onNavigate("announcements") },
                        colors = CardDefaults.cardColors(
                            containerColor = if (urgentAnn.isUrgent) Color(0xFFFEF2F2) else MaterialTheme.colorScheme.surfaceVariant
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = if (urgentAnn.isUrgent) Icons.Default.Campaign else Icons.Default.Announcement,
                                contentDescription = null,
                                tint = if (urgentAnn.isUrgent) Color(0xFFDC2626) else MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(28.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = urgentAnn.title,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (urgentAnn.isUrgent) Color(0xFF991B1B) else MaterialTheme.colorScheme.onSurface,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = urgentAnn.content,
                                    fontSize = 11.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Icon(
                                Icons.Default.ChevronRight,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Admin Panel Module Navigation Grid
            item {
                Text(
                    text = "Modules & Management",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        NavCard("User Management", "Roles & Members", Icons.Default.PeopleAlt, Color(0xFF0284C7), Modifier.weight(1f)) { onNavigate("users") }
                        NavCard("Project Hub", "Progress & Teams", Icons.Default.RocketLaunch, Color(0xFF7C3AED), Modifier.weight(1f)) { onNavigate("projects") }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        NavCard("Events & RSVP", "Schedule & Passes", Icons.Default.CalendarMonth, Color(0xFF059669), Modifier.weight(1f)) { onNavigate("events") }
                        NavCard("Announcements", "News & Alerts", Icons.Default.NotificationsActive, Color(0xFFDC2626), Modifier.weight(1f)) { onNavigate("announcements") }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        NavCard("Learning Hub", "Notes & Papers", Icons.Default.MenuBook, Color(0xFFD97706), Modifier.weight(1f)) { onNavigate("resources") }
                        NavCard("Gallery", "Exhibitions & Photos", Icons.Default.Collections, Color(0xFF0891B2), Modifier.weight(1f)) { onNavigate("gallery") }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        NavCard("Certificates", "Issued Digital Badges", Icons.Default.WorkspacePremium, Color(0xFFBE185D), Modifier.weight(1f)) { onNavigate("certificates") }
                        NavCard("Attendance", "Event Check-In Roster", Icons.Default.FactCheck, Color(0xFF4338CA), Modifier.weight(1f)) { onNavigate("attendance") }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        NavCard("Activity Logs", "Security Audit Trail", Icons.Default.Shield, Color(0xFF374151), Modifier.weight(1f)) { onNavigate("logs") }
                        NavCard("Manual & Docs", "Setup & Build Guide", Icons.Default.HelpCenter, Color(0xFF059669), Modifier.weight(1f)) { onNavigate("docs") }
                    }
                }
            }

            // Audit Trail Preview for Super Admin & Panel Members
            val canViewLogs = currentUser?.role?.canViewAuditLogs() ?: false
            if (canViewLogs && logs.isNotEmpty()) {
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Recent Activity Logs",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                        TextButton(onClick = { onNavigate("logs") }) {
                            Text("View All")
                        }
                    }

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            logs.take(3).forEach { log ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.History,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "${log.action} (${log.userEmail})",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                        Text(
                                            text = log.details,
                                            fontSize = 11.sp,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    Text(
                                        text = log.timestamp.takeLast(8),
                                        fontSize = 10.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                if (log != logs.take(3).last()) {
                                    HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                                }
                            }
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
fun StatCard(title: String, count: String, icon: ImageVector, color: Color, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(
        modifier = modifier.clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.12f))
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = color, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.height(6.dp))
            Text(text = count, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = color)
            Text(text = title, fontSize = 10.sp, fontWeight = FontWeight.Medium, color = MaterialTheme.colorScheme.onSurface)
        }
    }
}

@Composable
fun NavCard(title: String, subtitle: String, icon: ImageVector, color: Color, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(
        modifier = modifier.clickable { onClick() },
        shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = color.copy(alpha = 0.15f),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.size(40.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(imageVector = icon, contentDescription = null, tint = color)
                }
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(text = title, fontSize = 13.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(text = subtitle, fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}
