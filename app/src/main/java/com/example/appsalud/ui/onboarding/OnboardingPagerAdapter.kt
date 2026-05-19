package com.example.appsalud.ui.onboarding

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.SeekBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.appsalud.R
import com.google.android.material.textfield.TextInputEditText

class OnboardingPagerAdapter(
    private val onDataCollected: (OnboardingData) -> Unit
) : RecyclerView.Adapter<OnboardingPagerAdapter.OnboardingViewHolder>() {

    private val data = OnboardingData()

    override fun getItemCount(): Int = 4

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OnboardingViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val view = when (viewType) {
            0 -> inflater.inflate(R.layout.onboarding_page1, parent, false)
            1 -> inflater.inflate(R.layout.onboarding_page2, parent, false)
            2 -> inflater.inflate(R.layout.onboarding_page3, parent, false)
            else -> inflater.inflate(R.layout.onboarding_page4, parent, false)
        }
        return OnboardingViewHolder(view, viewType)
    }

    override fun onBindViewHolder(holder: OnboardingViewHolder, position: Int) {
        holder.bind(data)
    }

    override fun getItemViewType(position: Int): Int = position

    fun collectData(): OnboardingData {
        return data
    }

    inner class OnboardingViewHolder(itemView: View, private val type: Int) : RecyclerView.ViewHolder(itemView) {

        fun bind(data: OnboardingData) {
            when (type) {
                0 -> bindPage1(data)
                1 -> bindPage2(data)
                2 -> bindPage3(data)
                3 -> bindPage4(data)
            }
        }

        private fun bindPage1(data: OnboardingData) {
            val etAge = itemView.findViewById<TextInputEditText>(R.id.etAge)
            val etWeight = itemView.findViewById<TextInputEditText>(R.id.etWeight)
            val etHeight = itemView.findViewById<TextInputEditText>(R.id.etHeight)

            etAge.setText(data.age?.toString() ?: "")
            etWeight.setText(data.weight?.toString() ?: "")
            etHeight.setText(data.height?.toString() ?: "")

            etAge.setOnFocusChangeListener { _, _ -> data.age = etAge.text.toString().toIntOrNull() }
            etWeight.setOnFocusChangeListener { _, _ -> data.weight = etWeight.text.toString().toFloatOrNull() }
            etHeight.setOnFocusChangeListener { _, _ -> data.height = etHeight.text.toString().toFloatOrNull() }
        }

        private fun bindPage2(data: OnboardingData) {
            val rgSex = itemView.findViewById<RadioGroup>(R.id.rgSex)
            val rgGoal = itemView.findViewById<RadioGroup>(R.id.rgGoal)

            rgSex.setOnCheckedChangeListener { _, checkedId ->
                data.sex = when (checkedId) {
                    R.id.rbMale -> "M"
                    R.id.rbFemale -> "F"
                    else -> null
                }
            }

            rgGoal.setOnCheckedChangeListener { _, checkedId ->
                data.goal = when (checkedId) {
                    R.id.rbLiveMore -> "vivir_mas"
                    R.id.rbEnergy -> "energia"
                    R.id.rbLoseFat -> "perder_grasa"
                    R.id.rbOptimize -> "optimizar"
                    else -> null
                }
            }
        }

        private fun bindPage3(data: OnboardingData) {
            val sbSleepHours = itemView.findViewById<SeekBar>(R.id.sbSleepHours)
            val sbSleepQuality = itemView.findViewById<SeekBar>(R.id.sbSleepQuality)
            val sbStress = itemView.findViewById<SeekBar>(R.id.sbStress)
            val tvSleepHours = itemView.findViewById<TextView>(R.id.tvSleepHours)
            val tvSleepQuality = itemView.findViewById<TextView>(R.id.tvSleepQuality)
            val tvStress = itemView.findViewById<TextView>(R.id.tvStress)

            sbSleepHours.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                    tvSleepHours.text = "$progress horas"
                    data.sleepHours = progress.toFloat()
                }
                override fun onStartTrackingTouch(seekBar: SeekBar?) {}
                override fun onStopTrackingTouch(seekBar: SeekBar?) {}
            })

            sbSleepQuality.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                    tvSleepQuality.text = "$progress/10"
                    data.sleepQuality = progress
                }
                override fun onStartTrackingTouch(seekBar: SeekBar?) {}
                override fun onStopTrackingTouch(seekBar: SeekBar?) {}
            })

            sbStress.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                    tvStress.text = "$progress/10"
                    data.stressLevel = progress
                }
                override fun onStartTrackingTouch(seekBar: SeekBar?) {}
                override fun onStopTrackingTouch(seekBar: SeekBar?) {}
            })
        }

        private fun bindPage4(data: OnboardingData) {
            val rgActivity = itemView.findViewById<RadioGroup>(R.id.rgActivity)

            rgActivity.setOnCheckedChangeListener { _, checkedId ->
                data.physicalActivity = when (checkedId) {
                    R.id.rbSedentary -> "sedentario"
                    R.id.rbLight -> "ligero"
                    R.id.rbModerate -> "moderado"
                    R.id.rbActive -> "activo"
                    R.id.rbVeryActive -> "muy_activo"
                    else -> null
                }
            }
        }
    }

    data class OnboardingData(
        var age: Int? = null,
        var sex: String? = null,
        var weight: Float? = null,
        var height: Float? = null,
        var goal: String? = null,
        var sleepHours: Float? = null,
        var sleepQuality: Int? = null,
        var stressLevel: Int? = null,
        var physicalActivity: String? = null
    )
}