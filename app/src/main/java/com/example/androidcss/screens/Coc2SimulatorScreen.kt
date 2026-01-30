package com.example.androidcss.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.androidcss.ui.theme.*

data class NetworkDevice(
    val id: Int,
    val name: String,
    var status: String,
    var ip: String?,
    var gateway: String?,
    var dns: String?,
    var dhcpEnabled: Boolean = false,
    var wifiConfigured: Boolean = false
)

@Composable
fun Coc2SimulatorScreen(navController: NavController) {
    var terminalOutput by remember { mutableStateOf("COC2 NETWORK SETUP SIMULATOR\nTESDA ASSESSMENT MODE\nSTATUS: NETWORK OFFLINE\nTYPE 'show devices' TO BEGIN") }
    var currentCommand by remember { mutableStateOf("") }
    var selectedDevice by remember { mutableStateOf<NetworkDevice?>(null) }
    var networkStatus by remember { mutableStateOf("OFFLINE") }
    val keyboardController = LocalSoftwareKeyboardController.current
    
    // Initialize devices
    val devices = remember {
        mutableStateListOf(
            NetworkDevice(1, "Router", "FACTORY_RESET", null, null, null),
            NetworkDevice(2, "Access Point", "FACTORY_RESET", null, null, null),
            NetworkDevice(3, "Server PC", "FACTORY_RESET", null, null, null),
            NetworkDevice(4, "Client PC", "FACTORY_RESET", null, null, null),
            NetworkDevice(5, "Client Laptop", "FACTORY_RESET", null, null, null)
        )
    }

    fun updateNetworkStatus(devicesList: List<NetworkDevice>, currentStatus: String, onStatusUpdate: (String) -> Unit) {
        val configuredDevices = devicesList.count { it.ip != null }
        val newStatus = when (configuredDevices) {
            0 -> "OFFLINE"
            1 -> "PARTIAL"
            devicesList.size -> "FULLY CONNECTED"
            else -> "PARTIAL"
        }
        onStatusUpdate(newStatus)
    }

    fun executeCommand(command: String) {
        val cmd = command.lowercase().trim()
        val parts = cmd.split(" ")
        
        when {
            cmd == "show devices" -> {
                val deviceList = devices.joinToString("\n") { device ->
                    "[${device.id}] ${device.name.padEnd(15)} - Status: ${device.status} | IP: ${device.ip ?: "None"}"
                }
                terminalOutput = "DEVICES FOUND:\n$deviceList\n\nNETWORK STATUS: $networkStatus\nCurrent device: ${selectedDevice?.name ?: "None"}"
            }
            
            cmd.startsWith("select ") && parts.size >= 2 -> {
                val deviceName = parts.drop(1).joinToString(" ")
                val device = devices.find { it.name.lowercase().contains(deviceName) }
                if (device != null) {
                    selectedDevice = device
                    terminalOutput = "SELECTED: ${device.name}\nType 'help' for available commands"
                } else {
                    terminalOutput = "ERROR: DEVICE NOT FOUND"
                }
            }
            
            cmd == "help" -> {
                terminalOutput = """AVAILABLE COMMANDS:
show devices - Display all devices
select <device> - Select device to configure
reset <device> - Reset device to factory
set ip <address> - Set IP address
set subnet <mask> - Set subnet mask
set gateway <address> - Set default gateway
set dns <address> - Set DNS server
enable dhcp - Enable DHCP server
disable dhcp - Disable DHCP server
configure wifi - Configure wireless settings
connect wifi - Connect to wireless network
show ip - Show current IP configuration
ping <ip> - Test connectivity
status - Show network status
help - Show this help"""
            }
            
            cmd.startsWith("set ip ") && parts.size >= 3 -> {
                val ip = parts.drop(2).joinToString(" ")
                if (selectedDevice != null) {
                    selectedDevice!!.ip = ip
                    selectedDevice!!.status = "IP_CONFIGURED"
                    terminalOutput = "IP SET: $ip"
                    updateNetworkStatus(devices, networkStatus) { networkStatus = it }
                } else {
                    terminalOutput = "ERROR: NO DEVICE SELECTED"
                }
            }
            
            cmd.startsWith("set gateway ") && parts.size >= 3 -> {
                val gateway = parts.drop(2).joinToString(" ")
                if (selectedDevice != null) {
                    selectedDevice!!.gateway = gateway
                    terminalOutput = "GATEWAY SET: $gateway"
                    updateNetworkStatus(devices, networkStatus) { networkStatus = it }
                } else {
                    terminalOutput = "ERROR: NO DEVICE SELECTED"
                }
            }
            
            cmd.startsWith("set dns ") && parts.size >= 3 -> {
                val dns = parts.drop(2).joinToString(" ")
                if (selectedDevice != null) {
                    selectedDevice!!.dns = dns
                    terminalOutput = "DNS SET: $dns"
                    updateNetworkStatus(devices, networkStatus) { networkStatus = it }
                } else {
                    terminalOutput = "ERROR: NO DEVICE SELECTED"
                }
            }
            
            cmd == "show ip" -> {
                if (selectedDevice != null) {
                    terminalOutput = """DEVICE: ${selectedDevice!!.name}
IP Address: ${selectedDevice!!.ip ?: "Not configured"}
Gateway: ${selectedDevice!!.gateway ?: "Not configured"}
DNS: ${selectedDevice!!.dns ?: "Not configured"}
DHCP: ${if (selectedDevice!!.dhcpEnabled) "Enabled" else "Disabled"}"""
                } else {
                    terminalOutput = "ERROR: NO DEVICE SELECTED"
                }
            }
            
            cmd.startsWith("ping ") && parts.size >= 2 -> {
                val targetIp = parts[1]
                val targetDevice = devices.find { it.ip == targetIp }
                if (targetDevice != null && selectedDevice != null && selectedDevice!!.ip != null) {
                    terminalOutput = "PING $targetIp\nReply from $targetIp: bytes=32 time=1ms TTL=64\nReply from $targetIp: bytes=32 time=1ms TTL=64\nReply from $targetIp: bytes=32 time=1ms TTL=64\nReply from $targetIp: bytes=32 time=1ms TTL=64"
                } else {
                    terminalOutput = "PING FAILED: Destination unreachable"
                }
            }
            
            cmd == "status" -> {
                val configuredDevices = devices.count { it.ip != null }
                terminalOutput = """NETWORK STATUS: $networkStatus
Devices configured: $configuredDevices/${devices.size}
Current device: ${selectedDevice?.name ?: "None"}"""
            }
            
            else -> {
                terminalOutput = "ERROR: INVALID COMMAND"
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
                    .padding(top = 16.dp),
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
                    text = "COC2 Network Simulator",
                    color = White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Terminal Output
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                colors = CardDefaults.cardColors(
                    containerColor = Color.Black
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp)
                ) {
                    Text(
                        text = terminalOutput,
                        color = Color(0xFF00FF00),
                        fontFamily = FontFamily.Monospace,
                        fontSize = 12.sp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .verticalScroll(rememberScrollState())
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Command Input
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = ">",
                    color = Color(0xFF00FF00),
                    fontFamily = FontFamily.Monospace,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(end = 8.dp)
                )
                
                OutlinedTextField(
                    value = currentCommand,
                    onValueChange = { currentCommand = it },
                    modifier = Modifier.weight(1f),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = Color.Black,
                        focusedContainerColor = Color.Black,
                        unfocusedBorderColor = NeonCyan,
                        focusedBorderColor = NeonCyan,
                        unfocusedTextColor = Color(0xFF00FF00),
                        focusedTextColor = Color(0xFF00FF00),
                        cursorColor = Color(0xFF00FF00)
                    ),
                    textStyle = TextStyle(
                        fontFamily = FontFamily.Monospace,
                        color = Color(0xFF00FF00)
                    ),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    keyboardActions = KeyboardActions(
                        onDone = {
                            if (currentCommand.isNotEmpty()) {
                                executeCommand(currentCommand)
                                currentCommand = ""
                            }
                            keyboardController?.hide()
                        }
                    ),
                    singleLine = true
                )
            }
        }
    }
}
