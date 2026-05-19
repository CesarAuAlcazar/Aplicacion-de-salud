package com.example.appsalud.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.appsalud.data.local.entities.AdvancedHealthData
import kotlinx.coroutines.flow.Flow

@Dao
interface HealthDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHealthData(healthData: AdvancedHealthData)

    @Update
    suspend fun updateHealthData(healthData: AdvancedHealthData)

    @Query("SELECT * FROM advanced_health WHERE id = 'main'")
    fun getHealthData(): Flow<AdvancedHealthData?>

    @Query("SELECT * FROM advanced_health WHERE id = 'main'")
    suspend fun getHealthDataOnce(): AdvancedHealthData?

    // Actualizar solo sueño y estrés (para seguimiento semanal)
    @Query("UPDATE advanced_health SET sleepHours = :hours, sleepQuality = :quality, stressLevel = :stress WHERE id = 'main'")
    suspend fun updateWellness(hours: Float, quality: Int, stress: Int)

    @Query("DELETE FROM advanced_health")
    suspend fun deleteAll()
}