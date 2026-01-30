package com.example.androidcss.ui.theme

import androidx.compose.ui.graphics.Color

// SkillBoost CSS Design System Colors
val DeepNavyBlue = Color(0xFF0B1221)
val NeonCyan = Color(0xFF22D3EE)
val Magenta = Color(0xFFD946EF)
val SemiTransparentDarkBlue = Color(0xFF1E293B)
val White = Color(0xFFFFFFFF)
val Grey300 = Color(0xFFD1D5DB)

// Gradient Colors
val CyanMagentaGradient = androidx.compose.ui.graphics.Brush.linearGradient(
    colors = listOf(NeonCyan, Magenta)
)

val PinkPurpleGradient = androidx.compose.ui.graphics.Brush.linearGradient(
    colors = listOf(Magenta, Color(0xFF9333EA))
)