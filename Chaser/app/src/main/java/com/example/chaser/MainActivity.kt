package com.example.chaser

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.os.Looper

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        // Delay for 5 seconds before starting the next activity
        Handler(Looper.getMainLooper()).postDelayed({
            // Intent to start the NextActivity after the delay
            val intent = Intent(this@MainActivity,Register::class.java)
            startActivity(intent)
            // Finish the current activity so the user can't go back to the splash screen
            finish()
        }, 3000) // 5000 milliseconds = 5 seconds
    }
    }
