package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.User
import com.example.model.UserRole
import com.example.ui.viewmodel.ClubViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserManagementScreen(
    viewModel: ClubViewModel,
    onBack: () -> Unit
) {
    val users by viewModel.usersList.collectAsState()
    val currentUser by viewModel.currentUser.collectAsState()

    var searchQuery by remember { mutableStateOf("") }
    var selectedRoleFilter by remember { mutableStateOf<UserRole?>(null) }
    var userToChangeRole by remember { mutableStateOf<User?>(null) }

    val isSuperAdmin = currentUser?.role == UserRole.SUPER_ADMIN

    val filteredUsers = users.filter { u ->
        val matchesSearch = u.name.contains(searchQuery, ignoreCase = true) || u.email.contains(searchQuery, ignoreCase = true)
        val matchesRole = selectedRoleFilter == null || u.role == selectedRoleFilter
        matchesSearch && matchesRole
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("User Management", fontWeight = FontWeight.Bold) },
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
                .padding(16.dp)
        ) {
            // Super Admin Policy & Permission Notice
            val superAdminCount = users.count { it.role == UserRole.SUPER_ADMIN }
            Surface(
                color = if (isSuperAdmin) MaterialTheme.colorScheme.primaryContainer else Color(0xFFFEF3C7),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (isSuperAdmin) Icons.Default.AdminPanelSettings else Icons.Default.Info,
                        contentDescription = null,
                        tint = if (isSuperAdmin) MaterialTheme.colorScheme.onPrimaryContainer else Color(0xFFD97706)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = if (isSuperAdmin) "Super Admin Role Policy (${superAdminCount}/3 Assigned)" else "ReadOnly View: Only Super Admin can change roles.",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isSuperAdmin) MaterialTheme.colorScheme.onPrimaryContainer else Color(0xFF92400E)
                        )
                        Text(
                            text = "Only real people (registered members) can hold Super Admin status (Max 3).",
                            fontSize = 11.sp,
                            color = if (isSuperAdmin) MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f) else Color(0xFFB45309)
                        )
                    }
                }
            }

            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Search members by name or email") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Role Filter Chips
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                FilterChip(
                    selected = selectedRoleFilter == null,
                    onClick = { selectedRoleFilter = null },
                    label = { Text("All (${users.size})", fontSize = 11.sp) }
                )
                UserRole.values().take(4).forEach { role ->
                    FilterChip(
                        selected = selectedRoleFilter == role,
                        onClick = { selectedRoleFilter = if (selectedRoleFilter == role) null else role },
                        label = { Text(role.displayName, fontSize = 11.sp) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(filteredUsers, key = { it.id }) { user ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .padding(14.dp)
                                .fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.primaryContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = user.name.take(1).uppercase(),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = user.name,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = user.email,
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = "${user.department} • Joined: ${user.joinedDate}",
                                    fontSize = 11.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Column(horizontalAlignment = Alignment.End) {
                                Surface(
                                    color = when(user.role) {
                                        UserRole.SUPER_ADMIN -> Color(0xFFFEE2E2)
                                        UserRole.PANEL_MEMBER -> Color(0xFFF3E8FF)
                                        UserRole.TEAM_LEADER -> Color(0xFFE0F2FE)
                                        UserRole.MEMBER -> Color(0xFFD1FAE5)
                                        UserRole.GUEST -> Color(0xFFF3F4F6)
                                    },
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text(
                                        text = user.role.displayName,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = when(user.role) {
                                            UserRole.SUPER_ADMIN -> Color(0xFF991B1B)
                                            UserRole.PANEL_MEMBER -> Color(0xFF6B21A8)
                                            UserRole.TEAM_LEADER -> Color(0xFF075985)
                                            UserRole.MEMBER -> Color(0xFF065F46)
                                            UserRole.GUEST -> Color(0xFF374151)
                                        },
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }

                                if (isSuperAdmin) {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    TextButton(
                                        onClick = { userToChangeRole = user },
                                        contentPadding = PaddingValues(horizontal = 4.dp, vertical = 0.dp)
                                    ) {
                                        Text("Change Role", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // Role Edit Dialog for Super Admin
    if (userToChangeRole != null) {
        val target = userToChangeRole!!
        AlertDialog(
            onDismissRequest = { userToChangeRole = null },
            title = { Text("Assign Role to ${target.name}") },
            text = {
                Column {
                    Text("Select new role permission level:")
                    Spacer(modifier = Modifier.height(12.dp))
                    UserRole.values().forEach { r ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    viewModel.updateUserRole(target.id, r)
                                    userToChangeRole = null
                                }
                                .padding(vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = target.role == r,
                                onClick = {
                                    viewModel.updateUserRole(target.id, r)
                                    userToChangeRole = null
                                }
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(r.displayName, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                Text("Level ${r.level} permissions", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            },
            confirmButton = {},
            dismissButton = {
                TextButton(onClick = { userToChangeRole = null }) {
                    Text("Cancel")
                }
            }
        )
    }
}
