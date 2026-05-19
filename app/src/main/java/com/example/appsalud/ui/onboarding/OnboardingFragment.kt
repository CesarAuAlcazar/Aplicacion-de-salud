// ui/onboarding/OnboardingFragment.kt
package com.example.appsalud.ui.onboarding

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.findNavController
import androidx.viewpager2.widget.ViewPager2
import com.example.appsalud.R
import com.example.appsalud.data.local.entities.AdvancedHealthData
import com.example.appsalud.data.local.entities.UserProfile
import com.example.appsalud.databinding.FragmentOnboardingBinding
import com.google.android.material.button.MaterialButton

class OnboardingFragment : Fragment() {

    private var _binding: FragmentOnboardingBinding? = null
    private val binding get() = _binding!!
    private val viewModel: OnboardingViewModel by viewModels()
    private lateinit var viewPager: ViewPager2
    private lateinit var adapter: OnboardingPagerAdapter
    private lateinit var btnNext: MaterialButton
    private lateinit var btnPrev: MaterialButton

    // ✅ Guardar la página actual
    private var currentPage = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOnboardingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupViews()
        setupViewPager()
        setupButtons()

        // ✅ Restaurar la página guardada
        savedInstanceState?.let {
            currentPage = it.getInt("current_page", 0)
            viewPager.currentItem = currentPage
        }
    }

    // ✅ Guardar estado antes de que el fragment sea destruido
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("current_page", viewPager.currentItem)
        // Guardar los datos ingresados
        val data = adapter.collectData()
        outState.putBundle("onboarding_data", Bundle().apply {
            putInt("age", data.age ?: -1)
            putString("sex", data.sex)
            putFloat("weight", data.weight ?: -1f)
            putFloat("height", data.height ?: -1f)
            putString("goal", data.goal)
            putFloat("sleepHours", data.sleepHours ?: -1f)
            putInt("sleepQuality", data.sleepQuality ?: -1)
            putInt("stressLevel", data.stressLevel ?: -1)
            putString("physicalActivity", data.physicalActivity)
        })
    }

    // ✅ Restaurar datos guardados
    override fun onViewStateRestored(savedInstanceState: Bundle?) {
        super.onViewStateRestored(savedInstanceState)
        savedInstanceState?.let {
            val savedData = it.getBundle("onboarding_data")
            savedData?.let { bundle ->
                val data = adapter.collectData()
                data.age = if (bundle.getInt("age") != -1) bundle.getInt("age") else null
                data.sex = bundle.getString("sex")
                data.weight = if (bundle.getFloat("weight") != -1f) bundle.getFloat("weight") else null
                data.height = if (bundle.getFloat("height") != -1f) bundle.getFloat("height") else null
                data.goal = bundle.getString("goal")
                data.sleepHours = if (bundle.getFloat("sleepHours") != -1f) bundle.getFloat("sleepHours") else null
                data.sleepQuality = if (bundle.getInt("sleepQuality") != -1) bundle.getInt("sleepQuality") else null
                data.stressLevel = if (bundle.getInt("stressLevel") != -1) bundle.getInt("stressLevel") else null
                data.physicalActivity = bundle.getString("physicalActivity")
            }
        }
    }

    private fun setupViews() {
        viewPager = binding.viewPager
        btnNext = binding.btnNext
        btnPrev = binding.btnPrev
    }

    private fun setupViewPager() {
        adapter = OnboardingPagerAdapter { }
        viewPager.adapter = adapter

        // ✅ Evitar que el teclado cierre el ViewPager
        viewPager.isUserInputEnabled = false  // Solo navegar con botones
    }

    private fun setupButtons() {
        btnPrev.setOnClickListener {
            if (viewPager.currentItem > 0) {
                viewPager.currentItem = viewPager.currentItem - 1
            }
        }

        btnNext.setOnClickListener {
            if (viewPager.currentItem < 3) {
                viewPager.currentItem = viewPager.currentItem + 1
            } else {
                saveAllData()
            }
        }

        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                btnPrev.visibility = if (position == 0) View.GONE else View.VISIBLE
                btnNext.text = if (position == 3) "Finalizar" else "Siguiente"
            }
        })
    }

    private fun saveAllData() {
        val data = adapter.collectData()

        // Validar datos
        if (data.age == null || data.sex == null || data.weight == null ||
            data.height == null || data.goal == null || data.sleepHours == null ||
            data.sleepQuality == null || data.stressLevel == null || data.physicalActivity == null) {
            Toast.makeText(requireContext(), "Por favor completa todas las preguntas", Toast.LENGTH_LONG).show()
            return
        }

        // Crear perfil
        val profile = UserProfile(
            id = "main",
            age = data.age!!,
            sex = data.sex!!,
            weight = data.weight!!,
            height = data.height!!,
            goal = data.goal!!
        )

        // Crear datos de salud
        val healthData = AdvancedHealthData(
            id = "main",
            glucose = null,
            testosterone = null,
            vitaminD = null,
            sleepHours = data.sleepHours!!,
            sleepQuality = data.sleepQuality!!,
            stressLevel = data.stressLevel!!,
            physicalActivity = data.physicalActivity!!
        )

        // Guardar datos y navegar
        viewModel.saveAllData(profile, healthData) {
            requireActivity().runOnUiThread {
                // Guardar preferencia
                val sharedPref = requireActivity().getSharedPreferences("app_prefs", android.content.Context.MODE_PRIVATE)
                sharedPref.edit().putBoolean("isFirstLaunch", false).apply()

                Toast.makeText(requireContext(), "¡Bienvenido a Appsalud!", Toast.LENGTH_LONG).show()

                // Navegar y limpiar back stack
                try {
                    val navController = view?.findNavController()
                    navController?.popBackStack(R.id.onboardingFragment, true)
                    navController?.navigate(R.id.dashboardFragment)
                } catch (e: Exception) {
                    android.util.Log.e("Onboarding", "Error de navegación: ${e.message}")
                    // Fallback: intentar de nuevo
                    view?.findNavController()?.navigate(R.id.dashboardFragment)
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}