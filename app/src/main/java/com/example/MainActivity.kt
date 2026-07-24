package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.ui.screens.*
import com.example.ui.theme.ScienceClubTheme
import com.example.ui.viewmodel.ClubViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: ClubViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val isDarkTheme by viewModel.isDarkTheme.collectAsState()
            val userMessage by viewModel.userMessage.collectAsState()
            val currentRoute by viewModel.currentRoute.collectAsState()

            val snackbarHostState = remember { SnackbarHostState() }

            LaunchedEffect(userMessage) {
                userMessage?.let { msg ->
                    snackbarHostState.showSnackbar(msg)
                    viewModel.clearUserMessage()
                }
            }

            ScienceClubTheme(darkTheme = isDarkTheme) {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
                ) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        AppNavigationContent(currentRoute = currentRoute, viewModel = viewModel)
                    }
                }
            }
        }
    }
}

@Composable
fun AppNavigationContent(currentRoute: String, viewModel: ClubViewModel) {
    when (currentRoute) {
        "splash" -> SplashScreen(
            onSplashFinished = { viewModel.navigateTo("dashboard") }
        )
        "login" -> LoginScreen(
            viewModel = viewModel,
            onLoginSuccess = { viewModel.navigateTo("dashboard") }
        )
        "dashboard" -> DashboardScreen(
            viewModel = viewModel,
            onNavigate = { route -> viewModel.navigateTo(route) }
        )
        "users" -> UserManagementScreen(
            viewModel = viewModel,
            onBack = { viewModel.navigateTo("dashboard") }
        )
        "projects" -> ProjectsScreen(
            viewModel = viewModel,
            onBack = { viewModel.navigateTo("dashboard") }
        )
        "events" -> EventsScreen(
            viewModel = viewModel,
            onBack = { viewModel.navigateTo("dashboard") }
        )
        "announcements" -> AnnouncementsScreen(
            viewModel = viewModel,
            onBack = { viewModel.navigateTo("dashboard") }
        )
        "resources" -> LearningHubScreen(
            viewModel = viewModel,
            onBack = { viewModel.navigateTo("dashboard") }
        )
        "gallery" -> GalleryScreen(
            viewModel = viewModel,
            onBack = { viewModel.navigateTo("dashboard") }
        )
        "certificates" -> CertificatesScreen(
            viewModel = viewModel,
            onBack = { viewModel.navigateTo("dashboard") }
        )
        "attendance" -> AttendanceScreen(
            viewModel = viewModel,
            onBack = { viewModel.navigateTo("dashboard") }
        )
        "logs" -> ActivityLogsScreen(
            viewModel = viewModel,
            onBack = { viewModel.navigateTo("dashboard") }
        )
        "profile" -> ProfileScreen(
            viewModel = viewModel,
            onBack = { viewModel.navigateTo("dashboard") }
        )
        "docs" -> DocumentationScreen(
            viewModel = viewModel,
            onBack = { viewModel.navigateTo("dashboard") }
        )
        else -> DashboardScreen(
            viewModel = viewModel,
            onNavigate = { route -> viewModel.navigateTo(route) }
        )
    }
}
