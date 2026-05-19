package com.example.appsalud.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "advanced_health")
data class AdvancedHealthData(
    @PrimaryKey val id: String = "main",
    val glucose: Float?,        // mg/dL (puede ser null)
    val testosterone: Float?,   // ng/dL
    val vitaminD: Float?,       // ng/mL
    val sleepHours: Float,
    val sleepQuality: Int,      // 1-10
    val stressLevel: Int,       // 1-10
    val physicalActivity: String // "baja", "media", "alta"
)