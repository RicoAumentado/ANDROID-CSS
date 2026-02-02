package com.example.androidcss.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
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
fun Coc3SimulatorScreen(navController: NavController) {
    var terminalOutput by remember { mutableStateOf("COC3 SERVER SETUP SIMULATOR\nTESDA CSS NCII ASSESSMENT\nTYPE 'help' FOR COMMANDS\n\n[1] System Check") }
    var currentCommand by remember { mutableStateOf("") }
    var currentStep by remember { mutableStateOf(1) }
    val keyboardController = LocalSoftwareKeyboardController.current
    val scrollState = rememberScrollState()

    // Auto-scroll to bottom when new output is added
    LaunchedEffect(terminalOutput) {
        scrollState.scrollTo(scrollState.maxValue)
    }

    val commands = mapOf(
        "help" to """
            AVAILABLE COMMANDS:
            systeminfo - Check system information
            ipconfig - Show IP configuration
            setip [ip] [mask] [gateway] - Set static IP
            setdns [ip] - Set DNS server
            rename [newname] - Rename server
            install [feature] - Install server features (AD-DS, DNS, DHCP)
            test - Run connectivity tests
            clear - Clear terminal
            help - Show this help
        """.trimIndent(),
        
        "systeminfo" to """
            Host Name:                 SERVER1
            OS Name:                   Microsoft Windows Server 2019 Standard
            OS Version:                10.0.17763 N/A Build 17763
            OS Manufacturer:           Microsoft Corporation
            OS Configuration:          Primary Domain Controller
            Registered Owner:          TESDA-CSS
            Registered Organization:   TESDA
        """.trimIndent(),
        
        "ipconfig" to """
            Ethernet adapter Ethernet:
               Connection-specific DNS Suffix  : 
               IPv4 Address. . . . . . . . . . : 192.168.1.10
               Subnet Mask . . . . . . . . . . : 255.255.255.0
               Default Gateway . . . . . . . . : 192.168.1.1
        """.trimIndent(),
        
        "test" to """
            Testing server configuration...
            [✓] DNS Resolution: SUCCESS
            [✓] Active Directory: RUNNING
            [✓] DHCP Service: ACTIVE
            [✓] Network Connectivity: OK
            \nAll tests completed successfully!
        """.trimIndent()
    )

    fun executeCommand(command: String) {
        val cmd = command.lowercase().trim()
        val output = when {
            cmd == "help" -> commands["help"] ?: ""
            cmd == "systeminfo" -> commands["systeminfo"] ?: ""
            cmd == "ipconfig" -> commands["ipconfig"] ?: ""
            cmd.startsWith("setip ") -> "[✓] IP configuration updated successfully"
            cmd.startsWith("setdns ") -> "[✓] DNS server configured"
            cmd.startsWith("rename ") -> "[!] System will restart to apply changes"
            cmd.startsWith("install ") -> when {
                cmd.contains("ad-ds") -> "[✓] Active Directory Domain Services installed"
                cmd.contains("dns") -> "[✓] DNS Server role installed"
                cmd.contains("dhcp") -> "[✓] DHCP Server role installed"
                else -> "[!] Unknown feature"
            }
            cmd == "test" -> commands["test"] ?: ""
            cmd == "clear" -> ""
            else -> "Command not recognized. Type 'help' for available commands."
        }
        
        terminalOutput += "\n\n> $command\n$output"
        
        // Auto-scroll to bottom
        // (Handled by LazyColumn's scroll state in the UI)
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
                    text = "COC3 SERVER SIMULATOR",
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
                        executeCommand(currentCommand)
                        currentCommand = ""
                        keyboardController?.hide()
                    }
                ),
                placeholder = {
                    Text(
                        "Type command here...",
                        color = Color.LightGray,
                        fontSize = 14.sp
                    )
                }
            )
        }
    }
}
