package com.example.androidcss.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.androidcss.ui.theme.*

@Composable
fun WindowsServerSimulatorScreen(navController: NavController) {
    var terminalOutput by remember { mutableStateOf("DHCP\nType the number\n[1] Configure.\n[2] Add roles and features.\n[3] Add others server to manage.\n[4] Create a server group.\n[5] Connect this server to cloud server.") }
    var currentCommand by remember { mutableStateOf("") }
    var currentScreen by remember { mutableStateOf("main") }
    val keyboardController = LocalSoftwareKeyboardController.current
    val scrollState = rememberScrollState()

    LaunchedEffect(terminalOutput) {
        scrollState.scrollTo(scrollState.maxValue)
    }

    fun processInput(input: String) {
        val choice = input.trim()
        
        when (currentScreen) {
            "main" -> {
                when (choice) {
                    "1" -> {
                        terminalOutput += "\n\n> $choice\nDHCP Configuration\n[1] Complete\n[2] Back"
                        currentScreen = "dhcp-config"
                    }
                    "2" -> {
                        terminalOutput += "\n\n> $choice\n\nBefore you begin\nThis wizard helps you install roles, role services, or features.\nYou determine which roles, role services, or features to install\nbased on the computing needs of your organization, such as\nsharing documents, or hosting a website.\n\nTo continue\n[1] Next\n[2] Cancel\n[3] Exit"
                        currentScreen = "before-begin"
                    }
                    "3" -> {
                        terminalOutput += "\n\n> $choice\n\nSession terminated."
                        currentScreen = "terminated"
                    }
                    "4" -> {
                        terminalOutput += "\n\n> $choice\n\nServer Group Creation\n[1] Create new group\n[2] Back"
                        currentScreen = "server-group"
                    }
                    "5" -> {
                        terminalOutput += "\n\n> $choice\n\nCloud Connection\n[1] Connect to Azure\n[2] Connect to AWS\n[3] Back"
                        currentScreen = "cloud-connect"
                    }
                    else -> {
                        terminalOutput += "\n\n> $choice\nInvalid selection. Please choose 1-5."
                    }
                }
            }
            
            "dhcp-config" -> {
                when (choice) {
                    "1" -> {
                        terminalOutput += "\n\n> $choice\nDHCP configuration completed successfully.\n\nDHCP\nType the number\n[1] Configure.\n[2] Add roles and features.\n[3] Add others server to manage.\n[4] Create a server group.\n[5] Connect this server to cloud server."
                        currentScreen = "main"
                    }
                    "2" -> {
                        terminalOutput += "\n\n> $choice\n\nDHCP\nType the number\n[1] Configure.\n[2] Add roles and features.\n[3] Add others server to manage.\n[4] Create a server group.\n[5] Connect this server to cloud server."
                        currentScreen = "main"
                    }
                    else -> {
                        terminalOutput += "\n\n> $choice\nInvalid selection. Please choose 1-2."
                    }
                }
            }
            
            "before-begin" -> {
                when (choice) {
                    "1" -> {
                        terminalOutput += "\n\n> $choice\n\nSelect installation type. You can install roles and features on a running\nphysical computer or virtual machine, or on an offline virtual hard disk (VHD).\n\n[1] Role-based or feature-based installation\n[2] Remote Desktop Service installation"
                        currentScreen = "installation-type"
                    }
                    "2" -> {
                        terminalOutput += "\n\n> $choice\n\nDHCP\nType the number\n[1] Configure.\n[2] Add roles and features.\n[3] Add others server to manage.\n[4] Create a server group.\n[5] Connect this server to cloud server."
                        currentScreen = "main"
                    }
                    "3" -> {
                        terminalOutput += "\n\n> $choice\n\nSession terminated."
                        currentScreen = "terminated"
                    }
                    else -> {
                        terminalOutput += "\n\n> $choice\nInvalid selection. Please choose 1-3."
                    }
                }
            }
            
            "installation-type" -> {
                when (choice) {
                    "1", "2" -> {
                        terminalOutput += "\n\n> $choice\n\nType:\n[1] Continue\n[2] Cancel"
                        currentScreen = "type-confirmation"
                    }
                    else -> {
                        terminalOutput += "\n\n> $choice\nInvalid selection. Please choose 1-2."
                    }
                }
            }
            
            "type-confirmation" -> {
                when (choice) {
                    "1" -> {
                        terminalOutput += "\n\n> $choice\n\nName        Ip Address          Operating System\nWin-G7      192.168.100.1       Microsoft Windows Server\n\n[1] Next\n[2] Cancel"
                        currentScreen = "server-selection"
                    }
                    "2" -> {
                        terminalOutput += "\n\n> $choice\n\nDHCP\nType the number\n[1] Configure.\n[2] Add roles and features.\n[3] Add others server to manage.\n[4] Create a server group.\n[5] Connect this server to cloud server."
                        currentScreen = "main"
                    }
                    else -> {
                        terminalOutput += "\n\n> $choice\nInvalid selection. Please choose 1-2."
                    }
                }
            }
            
            "server-selection" -> {
                when (choice) {
                    "1" -> {
                        terminalOutput += "\n\n> $choice\n\n[Active Directory Domain Services (Installed)]\n[DNS Server Installed]\n[DHCP Server]\n\n[1] Next\n[2] Cancel"
                        currentScreen = "roles-selection"
                    }
                    "2" -> {
                        terminalOutput += "\n\n> $choice\n\nDHCP\nType the number\n[1] Configure.\n[2] Add roles and features.\n[3] Add others server to manage.\n[4] Create a server group.\n[5] Connect this server to cloud server."
                        currentScreen = "main"
                    }
                    else -> {
                        terminalOutput += "\n\n> $choice\nInvalid selection. Please choose 1-2."
                    }
                }
            }
            
            "roles-selection" -> {
                when (choice) {
                    "1" -> {
                        terminalOutput += "\n\n> $choice\n\nThe Dynamic Host Configuration Protocol allows users to assign,\nor lease IP addresses to computers and other devices that are\nenabled as DHCP Clients.\n\nDHCP Server\n-> Launch the DHCP post-install wizard\n   Complete DHCP Configuration\n\n[1] Close"
                        currentScreen = "dhcp-complete"
                    }
                    "2" -> {
                        terminalOutput += "\n\n> $choice\n\nDHCP\nType the number\n[1] Configure.\n[2] Add roles and features.\n[3] Add others server to manage.\n[4] Create a server group.\n[5] Connect this server to cloud server."
                        currentScreen = "main"
                    }
                    else -> {
                        terminalOutput += "\n\n> $choice\nInvalid selection. Please choose 1-2."
                    }
                }
            }
            
            "dhcp-complete" -> {
                when (choice) {
                    "1" -> {
                        terminalOutput += "\n\n> $choice\n\nDHCP Server installation completed successfully.\n\nDHCP\nType the number\n[1] Configure.\n[2] Add roles and features.\n[3] Add others server to manage.\n[4] Create a server group.\n[5] Connect this server to cloud server."
                        currentScreen = "main"
                    }
                    else -> {
                        terminalOutput += "\n\n> $choice\nInvalid selection. Please choose 1."
                    }
                }
            }
            
            "server-group" -> {
                when (choice) {
                    "1" -> {
                        terminalOutput += "\n\n> $choice\nServer group created successfully.\n\nDHCP\nType the number\n[1] Configure.\n[2] Add roles and features.\n[3] Add others server to manage.\n[4] Create a server group.\n[5] Connect this server to cloud server."
                        currentScreen = "main"
                    }
                    "2" -> {
                        terminalOutput += "\n\n> $choice\n\nDHCP\nType the number\n[1] Configure.\n[2] Add roles and features.\n[3] Add others server to manage.\n[4] Create a server group.\n[5] Connect this server to cloud server."
                        currentScreen = "main"
                    }
                    else -> {
                        terminalOutput += "\n\n> $choice\nInvalid selection. Please choose 1-2."
                    }
                }
            }
            
            "cloud-connect" -> {
                when (choice) {
                    "1", "2" -> {
                        terminalOutput += "\n\n> $choice\nCloud connection initiated.\n\nDHCP\nType the number\n[1] Configure.\n[2] Add roles and features.\n[3] Add others server to manage.\n[4] Create a server group.\n[5] Connect this server to cloud server."
                        currentScreen = "main"
                    }
                    "3" -> {
                        terminalOutput += "\n\n> $choice\n\nDHCP\nType the number\n[1] Configure.\n[2] Add roles and features.\n[3] Add others server to manage.\n[4] Create a server group.\n[5] Connect this server to cloud server."
                        currentScreen = "main"
                    }
                    else -> {
                        terminalOutput += "\n\n> $choice\nInvalid selection. Please choose 1-3."
                    }
                }
            }
            
            "terminated" -> {
                terminalOutput += "\n\n> $choice\nSession already terminated."
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepNavyBlue)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { navController.popBackStack() }
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = White
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = "WINDOWS SERVER MANAGER",
                    color = White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // Terminal Output
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                color = Color.Black
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(scrollState)
                        .padding(16.dp)
                ) {
                    Text(
                        text = terminalOutput,
                        color = Color(0xFF00FF00),
                        fontFamily = FontFamily.Monospace,
                        fontSize = 14.sp,
                        lineHeight = 18.sp
                    )
                }
            }

            // Command Input
            OutlinedTextField(
                value = currentCommand,
                onValueChange = { currentCommand = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = White,
                    unfocusedTextColor = White,
                    cursorColor = NeonCyan,
                    focusedBorderColor = NeonCyan,
                    unfocusedBorderColor = Color.Gray,
                    unfocusedContainerColor = Color.DarkGray,
                    focusedContainerColor = Color.DarkGray
                ),
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(
                    onDone = {
                        if (currentCommand.isNotEmpty() && currentScreen != "terminated") {
                            processInput(currentCommand)
                        }
                        currentCommand = ""
                        keyboardController?.hide()
                    }
                ),
                placeholder = {
                    Text(
                        "Enter choice number...",
                        color = Color.LightGray,
                        fontSize = 14.sp
                    )
                }
            )
        }
    }
}
