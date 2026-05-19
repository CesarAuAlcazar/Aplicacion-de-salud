// ui/dashboard/RecommendationsAdapter.kt
package com.example.appsalud.ui.dashboard

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.appsalud.R
import com.example.appsalud.domain.usecases.Recommendation
import android.widget.TextView

class RecommendationsAdapter(
    private val recommendations: List<Recommendation>
) : RecyclerView.Adapter<RecommendationsAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_recomendation, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(recommendations[position])
    }

    override fun getItemCount(): Int = recommendations.size

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        private val tvIcon = itemView.findViewById<TextView>(R.id.tvIcon)
        private val tvTitle = itemView.findViewById<TextView>(R.id.tvTitle)
        private val tvDescription = itemView.findViewById<TextView>(R.id.tvDescription)
        private val chipPriority = itemView.findViewById<com.google.android.material.chip.Chip>(R.id.chipPriority)

        fun bind(recommendation: Recommendation) {
            tvIcon.text = recommendation.icon
            tvTitle.text = recommendation.title
            tvDescription.text = recommendation.description

            // Configurar chip según prioridad
            when (recommendation.priority) {
                1 -> {
                    chipPriority.text = "🔴 Prioridad alta"
                    chipPriority.chipBackgroundColor =
                        androidx.core.content.ContextCompat.getColorStateList(itemView.context, R.color.red_light)
                }
                2 -> {
                    chipPriority.text = "🟡 Prioridad media"
                    chipPriority.chipBackgroundColor =
                        androidx.core.content.ContextCompat.getColorStateList(itemView.context, R.color.yellow_light)
                }
                else -> {
                    chipPriority.text = "🟢 Sugerencia"
                    chipPriority.chipBackgroundColor =
                        androidx.core.content.ContextCompat.getColorStateList(itemView.context, R.color.green_light)
                }
            }
        }
    }
}