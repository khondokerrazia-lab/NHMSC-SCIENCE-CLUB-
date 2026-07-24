package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.Project
import com.example.model.UserRole
import com.example.ui.viewmodel.ClubViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProjectsScreen(
    viewModel: ClubViewModel,
    onBack: () -> Unit
) {
    val projects by viewModel.projectsList.collectAsState()
    val currentUser by viewModel.currentUser.collectAsState()

    var searchQuery by remember { mutableStateOf("") }
    var statusFilter by remember { mutableStateOf<String?>(null) }
    var showAddDialog by remember { mutableStateOf(false) }
    var selectedProjectForProgress by remember { mutableStateOf<Project?>(null) }

    val userRole = currentUser?.role ?: UserRole.GUEST
    val canAddProject = userRole.canUploadContent()

    val filteredProjects = projects.filter { p ->
        val matchesSearch = p.title.contains(searchQuery, ignoreCase = true) || p.description.contains(searchQuery, ignoreCase = true) || p.tags.contains(searchQuery, ignoreCase = true)
        val matchesStatus = statusFilter == null || p.status.equals(statusFilter, ignoreCase = true)
        matchesSearch && matchesStatus
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Project Hub", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    if (canAddProject) {
                        IconButton(onClick = { showAddDialog = true }) {
                            Icon(Icons.Default.Add, contentDescription = "New Project")
                        }
                    }
                }
            )
        },
        floatingActionButton = {
            if (canAddProject) {
                FloatingActionButton(
                    onClick = { showAddDialog = true },
                    containerColor = MaterialTheme.colorScheme.primary
                ) {
                    Icon(Icons.Default.Add, contentDescription = "New Project")
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Search projects by name, tags or leader") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = statusFilter == null,
                    onClick = { statusFilter = null },
                    label = { Text("All (${projects.size})", fontSize = 11.sp) }
                )
                listOf("In Progress", "Completed", "Proposed").forEach { s ->
                    FilterChip(
                        selected = statusFilter == s,
                        onClick = { statusFilter = if (statusFilter == s) null else s },
                        label = { Text(s, fontSize = 11.sp) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(filteredProjects, key = { it.id }) { project ->
                    val canManageThis = userRole.canManageProject(project.teamLeaderId, currentUser?.id ?: "")

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    color = when(project.status) {
                                        "Completed" -> Color(0xFFD1FAE5)
                                        "In Progress" -> Color(0xFFE0F2FE)
                                        else -> Color(0xFFFEF3C7)
                                    },
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text(
                                        text = project.status,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = when(project.status) {
                                            "Completed" -> Color(0xFF065F46)
                                            "In Progress" -> Color(0xFF075985)
                                            else -> Color(0xFF92400E)
                                        },
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }

                                Text(
                                    text = "Updated: ${project.lastUpdated}",
                                    fontSize = 11.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = project.title,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = project.description,
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            // Progress Bar
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Progress", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                                Text("${project.progressPercentage}%", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            LinearProgressIndicator(
                                progress = { project.progressPercentage / 100f },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp),
                                color = if (project.progressPercentage == 100) Color(0xFF10B981) else MaterialTheme.colorScheme.primary,
                                trackColor = MaterialTheme.colorScheme.surfaceVariant
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = "👨🔬 Lead: ${project.teamLeaderName} • Members: ${project.memberNamesJson}",
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    color = MaterialTheme.colorScheme.surfaceVariant,
                                    shape = RoundedCornerShape(4.dp)
                                ) {
                                    Text(
                                        text = "Tags: ${project.tags}",
                                        fontSize = 10.sp,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }

                                if (canManageThis) {
                                    OutlinedButton(
                                        onClick = { selectedProjectForProgress = project },
                                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
                                    ) {
                                        Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(14.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Update Progress", fontSize = 11.sp)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // Add Project Modal Dialog
    if (showAddDialog) {
        var title by remember { mutableStateOf("") }
        var desc by remember { mutableStateOf("") }
        var tags by remember { mutableStateOf("Physics, Robotics") }
        var members by remember { mutableStateOf(currentUser?.name ?: "Club Member") }

        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = { Text("Propose New Science Project") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        label = { Text("Project Title") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = desc,
                        onValueChange = { desc = it },
                        label = { Text("Description") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 2
                    )
                    OutlinedTextField(
                        value = tags,
                        onValueChange = { tags = it },
                        label = { Text("Tags (e.g. AI, Space, Chemistry)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = members,
                        onValueChange = { members = it },
                        label = { Text("Team Members") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    if (title.isNotBlank()) {
                        viewModel.saveProject(
                            id = null,
                            title = title,
                            description = desc,
                            teamLeaderId = currentUser?.id ?: "leader",
                            teamLeaderName = currentUser?.name ?: "Team Leader",
                            progress = 10,
                            status = "In Progress",
                            members = members,
                            tags = tags
                        )
                        showAddDialog = false
                    }
                }) {
                    Text("Publish Project")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    // Progress Update Slider Dialog
    if (selectedProjectForProgress != null) {
        val proj = selectedProjectForProgress!!
        var progressVal by remember { mutableStateOf(proj.progressPercentage.toFloat()) }

        AlertDialog(
            onDismissRequest = { selectedProjectForProgress = null },
            title = { Text("Update Progress: ${proj.title}") },
            text = {
                Column {
                    Text("Slide to set new completion percentage:", fontSize = 13.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("${progressVal.toInt()}%", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    Slider(
                        value = progressVal,
                        onValueChange = { progressVal = it },
                        valueRange = 0f..100f,
                        steps = 19
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    val status = if (progressVal >= 100f) "Completed" else "In Progress"
                    viewModel.updateProjectProgress(proj, progressVal.toInt())
                    selectedProjectForProgress = null
                }) {
                    Text("Save Progress")
                }
            },
            dismissButton = {
                TextButton(onClick = { selectedProjectForProgress = null }) {
                    Text("Cancel")
                }
            }
        )
    }
}
