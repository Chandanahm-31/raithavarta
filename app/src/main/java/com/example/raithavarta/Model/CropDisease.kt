package com.raithavarta.model

data class CropDisease(
    val name: String,
    val nameKannada: String,
    val cause: String,
    val causeKannada: String,
    val prevention: String,
    val preventionKannada: String,
    val pesticide: String,
    val pesticideKannada: String,
    val severity: DiseaseSeverity,
    val emoji: String
)

enum class DiseaseSeverity { LOW, MEDIUM, HIGH }