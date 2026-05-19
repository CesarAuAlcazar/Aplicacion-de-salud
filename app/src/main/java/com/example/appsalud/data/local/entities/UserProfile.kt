package com.example.appsalud.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserProfile(
    @PrimaryKey val id: String = "main",  // Solo un perfil por usuario
    val age: Int,
    val sex: String,  // "M", "F", "Otro"
    val weight: Float,  // kg
    val height: Float,  // cm
    val goal: String  // "perder_grasa", "vivir_mas", "energia"
)