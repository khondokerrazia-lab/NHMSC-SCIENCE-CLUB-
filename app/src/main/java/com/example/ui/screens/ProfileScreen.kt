package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.UserRole
import com.example.ui.theme.ScienceBluePrimary
import com.example.ui.viewmodel.ClubViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    viewModel: ClubViewModel,
    onBack: () -> Unit
) {
    val currentUser by viewModel.currentUser.collectAsState()

    var showEditDialog by remember { mutableStateOf(false) }

    val user = currentUser

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Profile", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.logout() }) {
                        Icon(Icons.Default.Logout, contentDescription = "Sign Out")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(90.dp)
                    .clip(CircleShape)
                    .background(ScienceBluePrimary),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = user?.name?.take(1)?.uppercase() ?: "U",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = user?.name ?: "User Name",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = user?.email ?: "user@nhmsc.org",
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(8.dp))

            val role = user?.role ?: UserRole.GUEST
            Surface(
                color = when(role) {
                    UserRole.SUPER_ADMIN -> Color(0xFFFEE2E2)
                    UserRole.PANEL_MEMBER -> Color(0xFFF3E8FF)
                    UserRole.TEAM_LEADER -> Color(0xFFE0F2FE)
                    UserRole.MEMBER -> Color(0xFFD1FAE5)
                    UserRole.GUEST -> Color(0xFFF3F4F6)
                },
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = "Role: ${role.displayName} (Level ${role.level})",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = when(role) {
                        UserRole.SUPER_ADMIN -> Color(0xFF991B1B)
                        UserRole.PANEL_MEMBER -> Color(0xFF6B21A8)
                        UserRole.TEAM_LEADER -> Color(0xFF075985)
                        UserRole.MEMBER -> Color(0xFF065F46)
                        UserRole.GUEST -> Color(0xFF374151)
                    },
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Profile Information", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    Spacer(modifier = Modifier.height(12.dp))

                    ProfileItem("Department", user?.department ?: "Science Club")
                    ProfileItem("Phone", user?.phone?.ifBlank { "Not provided" } ?: "Not provided")
                    ProfileItem("Member Since", user?.joinedDate ?: "2026")
                    ProfileItem("Bio", user?.bio?.ifBlank { "Passionate science club member." } ?: "")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = { showEditDialog = true },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Default.Edit, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Edit Profile Details")
            }
        }
    }

    if (showEditDialog && user != null) {
        var name by remember { mutableStateOf(user.name) }
        var dept by remember { mutableStateOf(user.department) }
        var phone by remember { mutableStateOf(user.phone) }
        var bio by remember { mutableStateOf(user.bio) }

        AlertDialog(
            onDismissRequest = { showEditDialog = false },
            title = { Text("Edit Profile") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = dept, onValueChange = { dept = it }, label = { Text("Department / Grade") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Phone") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = bio, onValueChange = { bio = it }, label = { Text("Bio") }, modifier = Modifier.fillMaxWidth())
                }
            },
            confirmButton = {
                Button(onClick = {
                    viewModel.updateProfile(name, dept, phone, bio)
                    showEditDialog = false
                }) {
                    Text("Save Changes")
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
fun ProfileItem(label: String, value: String) {
    Column(modifier = Modifier.padding(vertical = 4.dp)) {
        Text(label, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
        HorizontalDivider(modifier = Modifier.padding(top = 4.dp))
    }
}
