package com.example.appsalud.ui.dashboard

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.appsalud.data.local.database.AppDatabase
import com.example.appsalud.data.local.entities.AdvancedHealthData
import com.example.appsalud.data.local.entities.UserProfile
import com.example.appsalud.domain.usecases.DecisionEngine
import com.example.appsalud.domain.usecases.Recommendation
import com.example.appsalud.repository.HealthRepositoryImpl
import kotlinx.coroutines.launch


class DashboardViewModel(application: Application) : AndroidViewModel(application){

    private val database = AppDatabase.getDatabase(application)
    private val repository = HealthRepositoryImpl(database.userDao(), database.healthDao())
    private val decisionEngine = DecisionEngine()

    private val _recommendations = MutableLiveData<List<Recommendation>>()
    val recommendations: LiveData<List<Recommendation>> = _recommendations

    private val _userProfile = MutableLiveData<UserProfile?>()
    val userProfile: LiveData<UserProfile?> = _userProfile

    private val _healthData = MutableLiveData<AdvancedHealthData?>()
    val healthData: LiveData<AdvancedHealthData?> = _healthData

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    fun loadData() {
        viewModelScope.launch {
            _isLoading.value = true

            val profile = repository.getUserProfileOnce()
            val health = repository.getHealthDataOnce()

            _userProfile.value = profile
            _healthData.value = health

            if (profile != null && health != null) {
                val recommendations = decisionEngine.generateRecommendations(profile, health)
                _recommendations.value = recommendations
            }

            _isLoading.value = false
        }
    }

    fun updateWellness(sleepHours: Float, sleepQuality: Int, stressLevel: Int) {
        viewModelScope.launch {
            repository.updateWellness(sleepHours, sleepQuality, stressLevel)
            loadData() // Recargar datos para actualizar recomendaciones
        }
    }

    fun getGreeting(): String {
        val hour = java.util.Calendar.getInstance().get(java.util.Calendar.HOUR_OF_DAY)
        return when (hour) {
            in 0..11 -> "Buenos días"
            in 12..17 -> "Buenas tardes"
            else -> "Buenas noches"
        }
    }
}