package com.example.androidcss.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.androidcss.components.DashboardCard
import com.example.androidcss.components.ProgressCard
import com.example.androidcss.ui.theme.*

@Composable
fun DashboardScreen(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepNavyBlue)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Hello, User123!",
                        color = White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Ready to continue learning?",
                        color = Grey300,
                        fontSize = 14.sp
                    )
                }
                
                IconButton(
                    onClick = { navController.navigate("profile") }
                ) {
                    Icon(
                        imageVector = Icons.Default.AccountCircle,
                        contentDescription = "Profile",
                        tint = White,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            // Progress Card
            ProgressCard(
                progress = 0.66f,
                courseName = "COC 1 - Install & Configure Systems",
                onContinueClick = { /* Continue learning */ }
            )

            Spacer(modifier = Modifier.height(30.dp))

            // Navigation Tiles
            Text(
                text = "Explore",
                color = White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(20.dp))

            DashboardCard(
                title = "CLASSES",
                subtitle = "View all courses",
                icon = Icons.Default.Description,
                onClick = { navController.navigate("classes") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            DashboardCard(
                title = "REVIEWERS",
                subtitle = "Study materials",
                icon = Icons.Default.MenuBook,
                onClick = { /* Navigate to reviewers */ }
            )

            Spacer(modifier = Modifier.height(16.dp))

            DashboardCard(
                title = "COC2 SIMULATOR",
                subtitle = "Network setup practice",
                icon = Icons.Default.SettingsEthernet,
                onClick = { navController.navigate("coc2-simulator") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            DashboardCard(
                title = "CERTIFICATES",
                subtitle = "Your achievements",
                icon = Icons.Default.EmojiEvents,
                onClick = { /* Navigate to certificates */ }
            )

            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}
