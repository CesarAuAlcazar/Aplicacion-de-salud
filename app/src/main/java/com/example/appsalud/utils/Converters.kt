package com.example.appsalud.utils

import androidx.room.TypeConverter

class Converters {

    // Ejemplo: para guardar una lista de objetivos
    @TypeConverter
    fun fromStringList(value: List<String>): String {
        return value.joinToString(",")
    }

    @TypeConverter
    fun toStringList(value: String): List<String> {
        return value.split(",").filter { it.isNotEmpty() }
    }

    // También se pueden añadir convertidores para Date, etc.
}