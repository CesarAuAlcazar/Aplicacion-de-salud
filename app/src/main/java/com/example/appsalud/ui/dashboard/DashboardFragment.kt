package com.example.appsalud.ui.dashboard

import androidx.fragment.app.Fragment
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.appsalud.R
import com.example.appsalud.databinding.FragmentDashboardBinding
import com.example.appsalud.ui.followup.WeeklyFollowUpDialog

class DashboardFragment : Fragment() {
    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!
    private val viewModel: DashboardViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupObservers()
        setupClickListeners()

        viewModel.loadData()
    }

    private fun setupRecyclerView() {
        binding.rvRecommendations.layoutManager = LinearLayoutManager(requireContext())
    }

    private fun setupObservers() {
        viewModel.userProfile.observe(viewLifecycleOwner) { profile ->
            val greeting = "${viewModel.getGreeting()}, ${profile?.age ?: ""} años"
            binding.tvGreeting.text = greeting
        }

        viewModel.healthData.observe(viewLifecycleOwner) { health ->
            health?.let {
                binding.tvSleepScore.text = "${it.sleepQuality}/10"
                binding.tvStressScore.text = "${it.stressLevel}/10"
            }
        }

        viewModel.recommendations.observe(viewLifecycleOwner) { recommendations ->
            if (recommendations.isNotEmpty()) {
                val adapter = RecommendationsAdapter(recommendations)
                binding.rvRecommendations.adapter = adapter
            } else {
                binding.rvRecommendations.adapter = null
                Toast.makeText(requireContext(), "Cargando recomendaciones...", Toast.LENGTH_SHORT).show()
            }
        }

        // Calcular y mostrar IMC
        viewModel.userProfile.observe(viewLifecycleOwner) { profile ->
            profile?.let {
                val heightInMeters = it.height / 100
                val bmi = it.weight / (heightInMeters * heightInMeters)
                binding.tvBMI.text = String.format("%.1f", bmi)
            }
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            // Aquí podrías mostrar un ProgressBar
        }
    }

    private fun setupClickListeners() {
        binding.btnWeeklyFollowUp.setOnClickListener {
            val dialog = WeeklyFollowUpDialog { sleepHours, sleepQuality, stressLevel ->
                viewModel.updateWellness(sleepHours, sleepQuality, stressLevel)
                Toast.makeText(requireContext(), "¡Gracias por actualizar tu seguimiento!", Toast.LENGTH_SHORT).show()
            }
            dialog.show(parentFragmentManager, "WeeklyFollowUp")
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}