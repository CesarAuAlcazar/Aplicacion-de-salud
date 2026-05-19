package com.example.appsalud.repository

import com.example.appsalud.data.local.dao.HealthDao
import com.example.appsalud.data.local.dao.UserDao
import com.example.appsalud.data.local.entities.AdvancedHealthData
import com.example.appsalud.data.local.entities.UserProfile
import com.example.appsalud.domain.repository.HealthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull

class HealthRepositoryImpl(
    private val userDao: UserDao,
    private val healthDao: HealthDao
) : HealthRepository {

    override suspend fun saveUserProfile(profile: UserProfile) {
        userDao.insertUser(profile)
    }

    override fun getUserProfile(): Flow<UserProfile?> {
        return userDao.getUserProfile()
    }

    override suspend fun getUserProfileOnce(): UserProfile? {
        return userDao.getUserProfileOnce()
    }

    override suspend fun saveHealthData(healthData: AdvancedHealthData) {
        healthDao.insertHealthData(healthData)
    }

    override fun getHealthData(): Flow<AdvancedHealthData?> {
        return healthDao.getHealthData()
    }

    override suspend fun getHealthDataOnce(): AdvancedHealthData? {
        return healthDao.getHealthDataOnce()
    }

    override suspend fun updateWellness(sleepHours: Float, sleepQuality: Int, stressLevel: Int) {
        healthDao.updateWellness(sleepHours, sleepQuality, stressLevel)
    }
}