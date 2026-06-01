package com.leght.eps

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.leght.eps.fragments.DashboardFragment
import com.leght.eps.fragments.QRFragment
import com.leght.eps.fragments.SubjectsFragment
import com.leght.eps.fragments.AlertFragment

class MainActivity : AppCompatActivity() {
    private companion object {
        const val KEY_SELECTED_TAB = "selected_tab"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Handle window insets (status/navigation bar padding)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Setup bottom navigation to switch between fragments
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_nav)

        bottomNav.setOnItemSelectedListener { item ->
            val fragment = when (item.itemId) {
                R.id.navigation_dashboard -> DashboardFragment()
                R.id.navigation_qr_code -> QRFragment()
                R.id.navigation_subjects -> SubjectsFragment()
                R.id.navigation_alerts -> AlertFragment()
                else -> null
            }

            fragment?.let {
                supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, it)
                    .commit()
                true
            } ?: false
        }

        if (savedInstanceState == null) {
            bottomNav.selectedItemId = R.id.navigation_dashboard
        } else {
            bottomNav.selectedItemId = savedInstanceState.getInt(KEY_SELECTED_TAB, R.id.navigation_dashboard)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt(KEY_SELECTED_TAB, findViewById<BottomNavigationView>(R.id.bottom_nav).selectedItemId)
        super.onSaveInstanceState(outState)
    }
}