// ui/followup/WeeklyFollowUpDialog.kt
package com.example.appsalud.ui.followup

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import android.widget.SeekBar
import android.widget.TextView
import androidx.fragment.app.DialogFragment
import com.example.appsalud.R
import com.google.android.material.button.MaterialButton

class WeeklyFollowUpDialog(
    private val onSave: (sleepHours: Float, sleepQuality: Int, stressLevel: Int) -> Unit
) : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val builder = AlertDialog.Builder(requireContext())
        val inflater = requireActivity().layoutInflater
        val view = inflater.inflate(R.layout.dialog_weekly_followup, null)

        val sbSleepHours = view.findViewById<SeekBar>(R.id.sbSleepHours)
        val sbSleepQuality = view.findViewById<SeekBar>(R.id.sbSleepQuality)
        val sbStress = view.findViewById<SeekBar>(R.id.sbStress)
        val tvSleepHours = view.findViewById<TextView>(R.id.tvSleepHours)
        val tvSleepQuality = view.findViewById<TextView>(R.id.tvSleepQuality)
        val tvStress = view.findViewById<TextView>(R.id.tvStress)
        val btnSave = view.findViewById<MaterialButton>(R.id.btnSave)

        sbSleepHours.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                tvSleepHours.text = "$progress horas"
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        sbSleepQuality.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                tvSleepQuality.text = "$progress/10"
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        sbStress.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                tvStress.text = "$progress/10"
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        btnSave.setOnClickListener {
            onSave(
                sbSleepHours.progress.toFloat(),
                sbSleepQuality.progress,
                sbStress.progress
            )
            dismiss()
        }

        builder.setView(view)
            .setTitle("📊 Seguimiento semanal")
            .setMessage("¿Cómo ha sido tu semana?")

        return builder.create()
    }
}