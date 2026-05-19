package com.example.appsalud.domain.repository

import com.example.appsalud.data.local.entities.AdvancedHealthData
import com.example.appsalud.data.local.entities.UserProfile
import kotlinx.coroutines.flow.Flow

interface HealthRepository {
    suspend fun saveUserProfile(profile: UserProfile)
    fun getUserProfile(): Flow<UserProfile?>

    suspend fun getUserProfileOnce(): UserProfile?
    suspend fun saveHealthData(healthData: AdvancedHealthData)
    fun getHealthData(): Flow<AdvancedHealthData?>

    suspend fun getHealthDataOnce(): AdvancedHealthData?
    suspend fun updateWellness(sleepHours: Float, sleepQuality: Int, stressLevel: Int)
}