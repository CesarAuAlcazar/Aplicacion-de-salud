package com.example.appsalud.domain.usecases


import com.example.appsalud.data.local.entities.AdvancedHealthData
import com.example.appsalud.data.local.entities.UserProfile
import kotlin.math.pow
data class Recommendation(
    val id: String,
    val title: String,
    val description: String,
    val icon: String, // Emoji o icono
    val priority: Int, // 1 = urgente, 2 = importante, 3 = sugerencia
    val category: String // "sueño", "nutrición", "ejercicio", "estrés", "suplementos"
)

class DecisionEngine {

    fun generateRecommendations(
        profile: UserProfile,
        health: AdvancedHealthData
    ): List<Recommendation> {
        val recommendations = mutableListOf<Recommendation>()

        // Calcular IMC
        val bmi = calculateBMI(profile.weight, profile.height)

        // 1. ANÁLISIS DE SUEÑO
        if (health.sleepQuality < 5) {
            recommendations.add(
                Recommendation(
                    id = "sleep_1",
                    title = "😴 Crisis de sueño detectada",
                    description = "Tu calidad de sueño es crítica. Toma magnesio bisglicinato 1h antes de dormir y evita pantallas 2h antes.",
                    icon = "😴",
                    priority = 1,
                    category = "sueño"
                )
            )
        } else if (health.sleepQuality < 7) {
            recommendations.add(
                Recommendation(
                    id = "sleep_2",
                    title = "💤 Mejora tu sueño",
                    description = "Intenta dormir 30 min más. La melatonina (1mg) puede ayudar a regular tu ciclo circadiano.",
                    icon = "💤",
                    priority = 2,
                    category = "sueño"
                )
            )
        }

        // 2. ANÁLISIS DE ESTRÉS + FATIGA
        if (health.stressLevel > 7 && health.sleepQuality < 6) {
            recommendations.add(
                Recommendation(
                    id = "stress_1",
                    title = "🌿 Burnout prevention",
                    description = "Estrés alto + mal sueño. Ashwagandha 600mg/día + rutina de respiración 5 min cada mañana.",
                    icon = "🌿",
                    priority = 1,
                    category = "estrés"
                )
            )
        } else if (health.stressLevel > 7) {
            recommendations.add(
                Recommendation(
                    id = "stress_2",
                    title = "🧘 Gestión de estrés",
                    description = "Prueba meditación guiada (app Headspace) y reduce cafeína después de las 14h.",
                    icon = "🧘",
                    priority = 2,
                    category = "estrés"
                )
            )
        }

        // 3. ANÁLISIS DE PESO/IMC
        when {
            bmi > 30 -> {
                recommendations.add(
                    Recommendation(
                        id = "weight_1",
                        title = "⚖️ Protocolo pérdida de peso",
                        description = "Déficit calórico 25%. Prioriza proteína (2g/kg). Entrenamiento fuerza 4x/semana. Consulta a nutricionista.",
                        icon = "⚖️",
                        priority = 1,
                        category = "nutrición"
                    )
                )
            }
            bmi > 25 -> {
                recommendations.add(
                    Recommendation(
                        id = "weight_2",
                        title = "🥗 Optimización corporal",
                        description = "Déficit suave 15%. Ayuno intermitente 14/10 puede ayudarte. Camina 8000 pasos/día.",
                        icon = "🥗",
                        priority = 2,
                        category = "nutrición"
                    )
                )
            }
            bmi < 18.5 -> {
                recommendations.add(
                    Recommendation(
                        id = "weight_3",
                        title = "💪 Ganancia muscular",
                        description = "Superávit calórico 300kcal. Proteína 1.8g/kg. Entrenamiento fuerza 3x/semana.",
                        icon = "💪",
                        priority = 2,
                        category = "nutrición"
                    )
                )
            }
        }

        // 4. ANÁLISIS DE ACTIVIDAD FÍSICA
        when (health.physicalActivity) {
            "sedentario" -> {
                recommendations.add(
                    Recommendation(
                        id = "activity_1",
                        title = "🚶 Empieza a moverte",
                        description = "Comienza con 5000 pasos diarios. En 2 semanas, aumenta a 7000. Tu salud cardiovascular lo agradecerá.",
                        icon = "🚶",
                        priority = 1,
                        category = "ejercicio"
                    )
                )
            }
            "ligero" -> {
                recommendations.add(
                    Recommendation(
                        id = "activity_2",
                        title = "🏃 Sube el nivel",
                        description = "Añade 2 sesiones de fuerza/semana. El músculo es tu mejor aliado para la longevidad.",
                        icon = "🏃",
                        priority = 2,
                        category = "ejercicio"
                    )
                )
            }
        }

        // 5. RECOMENDACIONES BASADAS EN OBJETIVO
        when (profile.goal) {
            "vivir_mas" -> {
                recommendations.add(
                    Recommendation(
                        id = "goal_1",
                        title = "⏳ Longevidad activa",
                        description = "Prioriza: sueño 7-8h, ayuno intermitente, entrenamiento fuerza, y suplementa con Omega-3 y Vitamina D3.",
                        icon = "⏳",
                        priority = 2,
                        category = "suplementos"
                    )
                )
            }
            "energia" -> {
                recommendations.add(
                    Recommendation(
                        id = "goal_2",
                        title = "⚡ Energía sostenible",
                        description = "Reduce azúcares refinados. Complejo B + CoQ10 por la mañana. Hidratación adecuada (2-3L agua/día).",
                        icon = "⚡",
                        priority = 2,
                        category = "suplementos"
                    )
                )
            }
            "perder_grasa" -> {
                recommendations.add(
                    Recommendation(
                        id = "goal_3",
                        title = "🔥 Quema de grasa optimizada",
                        description = "Déficit 20%. Entrena en ayunas (opcional). Prioriza proteína y vegetales. Cardio 150min/semana.",
                        icon = "🔥",
                        priority = 2,
                        category = "nutrición"
                    )
                )
            }
        }

        // 6. RECOMENDACIONES PREMIUM POR EDAD
        if (profile.age > 50) {
            recommendations.add(
                Recommendation(
                    id = "age_1",
                    title = "👴 Optimización sénior",
                    description = "Suplementos clave: Magnesio, Vitamina D3+K2, Omega-3, y Colágeno. Revisa testosterona/vitamina D anualmente.",
                    icon = "👴",
                    priority = 2,
                    category = "suplementos"
                )
            )
        }

        // Ordenar por prioridad y limitar a 5 recomendaciones
        return recommendations.sortedBy { it.priority }.distinctBy { it.category }.take(5)
    }

    private fun calculateBMI(weight: Float, height: Float): Double {
        val heightInMeters = height / 100
        return (weight / heightInMeters.pow(2)).toDouble()
    }
}