package com.example.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.viewmodel.ClubViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DocumentationScreen(
    viewModel: ClubViewModel,
    onBack: () -> Unit
) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Permissions Matrix", "Installation Guide", "User Manual", "APK Build")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("App Documentation & Guides", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            ScrollableTabRow(selectedTabIndex = selectedTab) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title, fontSize = 12.sp, fontWeight = FontWeight.SemiBold) }
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                when (selectedTab) {
                    0 -> PermissionsMatrixGuide()
                    1 -> InstallationGuide()
                    2 -> UserManualGuide()
                    3 -> ApkBuildGuide()
                }
            }
        }
    }
}

@Composable
fun PermissionsMatrixGuide() {
    Card(shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("👑 Role Permissions Summary", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(8.dp))
            Text("1. Super Admin (3 Accounts: Khondoker Razia, Dr. A. K. M. Shamsuddin, Nusrat Jahan)\n• Full control over users, role assignment, announcements, projects, events, certificates, attendance & security logs.")
            Spacer(modifier = Modifier.height(6.dp))
            Text("2. Panel Member\n• Create/edit announcements, manage events & projects, upload learning resources, view members & logs.")
            Spacer(modifier = Modifier.height(6.dp))
            Text("3. Team Leader\n• Manage assigned project progress percentage, update team members, upload project files.")
            Spacer(modifier = Modifier.height(6.dp))
            Text("4. Member\n• View announcements, join projects, access learning hub, view events & gallery, edit own profile.")
            Spacer(modifier = Modifier.height(6.dp))
            Text("5. Guest\n• Read-only access to public announcements, events & gallery.")
        }
    }
}

@Composable
fun InstallationGuide() {
    Card(shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("📁 Installation Guide", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(8.dp))
            Text("1. Open project in Android Studio (Ladybug or newer).\n2. Connect Firebase: Add google-services.json to app/ folder.\n3. Verify Gradle dependencies: Firebase Auth, Firestore, Room, Compose Material3.\n4. Click Sync Project with Gradle Files.\n5. Run on device or streaming emulator.")
        }
    }
}

@Composable
fun UserManualGuide() {
    Card(shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("📖 User Manual", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(8.dp))
            Text("• Quick Demo Switcher: Use top bar role chip to test any of the 5 roles instantly.\n• Attendance Check-In: Navigate to Events, tap Check-In and enter the event passcode.\n• Project Progress: Team Leaders can adjust progress slider on assigned projects.\n• Certificates: Admins can issue digital certificates with unique codes.")
        }
    }
}

@Composable
fun ApkBuildGuide() {
    Card(shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("⚙️ APK Build Guide", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(8.dp))
            Text("1. To generate Debug APK:\n   gradle assembleDebug\n2. To generate Release APK / AAB:\n   gradle assembleRelease or gradle bundleRelease\n3. Export APK directly from AI Studio top menu.")
        }
    }
}
