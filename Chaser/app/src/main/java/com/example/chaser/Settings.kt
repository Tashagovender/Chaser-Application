package com.example.chaser

import android.content.Intent
import android.content.res.Configuration
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale
import android.content.SharedPreferences
import android.widget.Switch
import androidx.appcompat.app.AppCompatDelegate

class Settings : AppCompatActivity() {

    private var currentLang: String = "en"
    private lateinit var selectedLang: String
    private lateinit var sharedPref: SharedPreferences
    lateinit var switcher: Switch

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        switcher=findViewById(R.id.switchmode)

        // Initialize SharedPreferences
        sharedPref = getSharedPreferences("LanguagePrefs", MODE_PRIVATE)

        // Initialize the spinner and set the adapter
        val spinner: Spinner = findViewById(R.id.spinner)
        val langs = arrayOf("English", "Hindi", "Japanese")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, langs)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
        // Initialize BottomNavigationView and switcher
        initializeSwitch()
        // Get the current system language or stored language
        currentLang = sharedPref.getString("lang", Locale.getDefault().language) ?: "en"

        // Spinner item selection listener
        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                selectedLang = when (position) {
                    0 -> "en"
                    1 -> "hi"
                    2 -> "ja"
                    else -> "en"
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                // No action needed here
            }
        }

        // Set up the button to change the language
        val setLangButton: Button = findViewById(R.id.setlanguage)
        setLangButton.setOnClickListener {
            setLocale(selectedLang)
        }
    }

    // Method to change the app language
    private fun setLocale(lang: String) {
        if (lang != currentLang) {
            val locale = Locale(lang)
            Locale.setDefault(locale)
            val config = Configuration()
            config.setLocale(locale)

            // Update the app's configuration
            resources.updateConfiguration(config, resources.displayMetrics)

            // Store the selected language in SharedPreferences
            sharedPref.edit().putString("lang", lang).apply()

            // Restart the app to apply the new locale to all activities
            val intent = Intent(this, MainActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
        }
    }
    // Initialize the light/dark mode switch
    private fun initializeSwitch() {
        val currentNightMode = AppCompatDelegate.getDefaultNightMode()
        switcher.isChecked = currentNightMode == AppCompatDelegate.MODE_NIGHT_YES

        switcher.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
            recreate()
        }
    }
}

