package com.raithavarta.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "farming_tips")
data class FarmingTip(
    @PrimaryKey val id: Int,
    val cropName: String,
    val cropNameKannada: String,
    val tipTitle: String,
    val tipTitleKannada: String,
    val tipContent: String,
    val tipContentKannada: String,
    val category: String,
    val season: String,
    val imageEmoji: String,
    val gradientStart: Long,
    val gradientEnd: Long,
    var isFavorite: Boolean = false
)