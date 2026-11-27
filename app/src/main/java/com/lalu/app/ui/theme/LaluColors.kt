package com.lalu.app.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
data class LaluColors(
    val background: Color,
    val card: Color,
    val userBubble: Color,
    val textPrimary: Color,
    val textMuted: Color,
    val accent: Color,
    val border: Color,
    val success: Color,
    val link: Color,
    val statusBlue: Color,
    val statusBlueHalo: Color,
    val scrim: Color,
    val isDark: Boolean
)

val LaluDarkColors = LaluColors(
    background = Color(0xFF121212),
    card = Color(0xFF1E1E1E),
    userBubble = Color(0xFF272726),
    textPrimary = Color(0xFFF3F1EA),
    textMuted = Color(0xFFA19F96),
    accent = Color(0xFFC15F3C),
    border = Color(0xFF2E2E2D),
    success = Color(0xFF6FBF8B),
    link = Color(0xFF7BA7E8),
    statusBlue = Color(0xFF3B6FE0),
    statusBlueHalo = Color(0x403B6FE0),
    scrim = Color(0x99000000),
    isDark = true
)

val LaluLightColors = LaluColors(
    background = Color(0xFFFAF9F5),
    card = Color(0xFFFFFFFF),
    userBubble = Color(0xFFEFEDE4),
    textPrimary = Color(0xFF141413),
    textMuted = Color(0xFF6B6A63),
    accent = Color(0xFFC15F3C),
    border = Color(0xFFE2DFD3),
    success = Color(0xFF3F7D58),
    link = Color(0xFF2F6FC4),
    statusBlue = Color(0xFF3B6FE0),
    statusBlueHalo = Color(0x403B6FE0),
    scrim = Color(0x66141413),
    isDark = false
)
