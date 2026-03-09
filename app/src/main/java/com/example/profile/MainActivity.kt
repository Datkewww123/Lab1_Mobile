package com.example.profile

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Navigation setup
        val btnProfile = findViewById<android.widget.Button>(R.id.btn_profile)
        val btnExperience = findViewById<android.widget.Button>(R.id.btn_experience)
        val btnAbilities = findViewById<android.widget.Button>(R.id.btn_abilities)
        val btnContact = findViewById<android.widget.Button>(R.id.btn_contact)

        val sectionProfile = findViewById<android.widget.LinearLayout>(R.id.section_profile)
        val sectionExperience = findViewById<android.widget.LinearLayout>(R.id.section_experience)
        val sectionAbilities = findViewById<android.widget.LinearLayout>(R.id.section_abilities)
        val sectionContact = findViewById<android.widget.LinearLayout>(R.id.section_contact)

        // Set initial state
        showSection(sectionProfile, sectionExperience, sectionAbilities, sectionContact, 0)
        setActiveButton(btnProfile, btnExperience, btnAbilities, btnContact, 0)

        btnProfile.setOnClickListener {
            showSection(sectionProfile, sectionExperience, sectionAbilities, sectionContact, 0)
            setActiveButton(btnProfile, btnExperience, btnAbilities, btnContact, 0)
        }

        btnExperience.setOnClickListener {
            showSection(sectionProfile, sectionExperience, sectionAbilities, sectionContact, 1)
            setActiveButton(btnProfile, btnExperience, btnAbilities, btnContact, 1)
        }

        btnAbilities.setOnClickListener {
            showSection(sectionProfile, sectionExperience, sectionAbilities, sectionContact, 2)
            setActiveButton(btnProfile, btnExperience, btnAbilities, btnContact, 2)
        }

        btnContact.setOnClickListener {
            showSection(sectionProfile, sectionExperience, sectionAbilities, sectionContact, 3)
            setActiveButton(btnProfile, btnExperience, btnAbilities, btnContact, 3)
        }
    }

    private fun showSection(
        sectionProfile: View,
        sectionExperience: View,
        sectionAbilities: View,
        sectionContact: View,
        activeSection: Int
    ) {
        val sections = listOf(sectionProfile, sectionExperience, sectionAbilities, sectionContact)
        sections.forEachIndexed { index, section ->
            section.visibility = if (index == activeSection) View.VISIBLE else View.GONE
        }
    }

    private fun setActiveButton(
        btnProfile: android.widget.Button,
        btnExperience: android.widget.Button,
        btnAbilities: android.widget.Button,
        btnContact: android.widget.Button,
        activeButton: Int
    ) {
        val buttons = listOf(btnProfile, btnExperience, btnAbilities, btnContact)
        buttons.forEachIndexed { index, button ->
            if (index == activeButton) {
                button.setBackgroundColor(resources.getColor(android.R.color.holo_blue_light, null))
                button.setTextColor(resources.getColor(android.R.color.white, null))
            } else {
                button.setBackgroundColor(android.graphics.Color.TRANSPARENT)
                button.setTextColor(resources.getColor(android.R.color.darker_gray, null))
            }
        }
    }
}