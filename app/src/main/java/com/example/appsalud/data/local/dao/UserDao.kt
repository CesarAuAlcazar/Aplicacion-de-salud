package com.example.appsalud.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.appsalud.data.local.entities.UserProfile
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {

    // Insertar o reemplazar el perfil (si ya existe, se actualiza)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(userProfile: UserProfile)

    // Obtener el perfil (Flow observa cambios en tiempo real)
    @Query("SELECT * FROM user_profile WHERE id = 'main'")
    fun getUserProfile(): Flow<UserProfile?>

    // Obtener el perfil sin Flow (para una sola consulta)
    @Query("SELECT * FROM user_profile WHERE id = 'main'")
    suspend fun getUserProfileOnce(): UserProfile?

    // Actualizar peso y altura específicamente
    @Query("UPDATE user_profile SET weight = :weight, height = :height WHERE id = 'main'")
    suspend fun updateBodyMetrics(weight: Float, height: Float)

    // Eliminar perfil (útil para resetear la app)
    @Query("DELETE FROM user_profile")
    suspend fun deleteAll()
}