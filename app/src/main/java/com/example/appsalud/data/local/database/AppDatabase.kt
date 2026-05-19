package com.example.appsalud.data.local.database

import android.content.Context
import com.example.appsalud.utils.Converters
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.appsalud.data.local.dao.HealthDao
import com.example.appsalud.data.local.dao.UserDao
import com.example.appsalud.data.local.entities.AdvancedHealthData
import com.example.appsalud.data.local.entities.UserProfile

// Aquí listamos todas las entidades (tablas) que tiene la base de datos
@Database(
    entities = [UserProfile::class, AdvancedHealthData::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)  // Para convertir tipos especiales (más abajo lo creamos)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun healthDao(): HealthDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "appsalud_database"  // Nombre del archivo de la base de datos
                )
                    .fallbackToDestructiveMigration()  // Si cambias la versión, borra y recrea (solo desarrollo)
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}