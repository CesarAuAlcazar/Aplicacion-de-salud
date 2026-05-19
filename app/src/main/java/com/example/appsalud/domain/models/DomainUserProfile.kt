package com.example.appsalud.domain.models

// Este es el modelo "limpio" que usará el motor de decisión
data class DomainUserProfile(
    val age: Int,
    val sex: String,
    val weight: Float,
    val height: Float,
    val goal: String
)