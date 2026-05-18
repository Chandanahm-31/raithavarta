package com.raithavarta.model

data class UserPreferences(
    val isDarkMode: Boolean = false,
    val isKannada: Boolean = false,
    val notificationsEnabled: Boolean = true,
    val ttsEnabled: Boolean = true,
    val isLoggedIn: Boolean = false,
    val userName: String = ""
)