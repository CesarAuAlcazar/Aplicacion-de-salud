package com.example.appsalud.ui.onboarding

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.appsalud.data.local.database.AppDatabase
import com.example.appsalud.data.local.entities.AdvancedHealthData
import com.example.appsalud.data.local.entities.UserProfile
import com.example.appsalud.repository.HealthRepositoryImpl
import kotlinx.coroutines.launch

class OnboardingViewModel(application: Application) : AndroidViewModel(application) {

    // Obtener instancia de la base de datos
    private val database = AppDatabase.getDatabase(application)
    private val repository = HealthRepositoryImpl(database.userDao(), database.healthDao())

    // Función para guardar el perfil del usuario
    fun saveAllData(
        profile: UserProfile,
        healthData: AdvancedHealthData,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            repository.saveUserProfile(profile)
            repository.saveHealthData(healthData)
            onSuccess()
        }
    }
}