package com.example.appsalud

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.NavigationUI.setupActionBarWithNavController
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        try {
            val navController = findNavController(R.id.nav_host_fragment)
            setupActionBarWithNavController(this, navController)
            val sharedPref = getSharedPreferences("app_prefs", MODE_PRIVATE)
            val isFirstLaunch = sharedPref.getBoolean("isFirstLaunch", true)

            // Si NO es el primer lanzamiento, ir directamente al Dashboard
            if (!isFirstLaunch) {
                navController.navigate(R.id.dashboardFragment)
            }

        } catch (e: Exception) {
            e.printStackTrace()
            // Esto te mostrará el error exacto en Logcat
        }

    }

    override fun onSupportNavigateUp(): Boolean {
        return try {
            val navController = findNavController(R.id.nav_host_fragment)
            navController.navigateUp() || super.onSupportNavigateUp()
        } catch (e: Exception) {
            super.onSupportNavigateUp()
        }
    }
}