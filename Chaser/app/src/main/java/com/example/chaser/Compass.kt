package com.example.chaser

import android.content.Context
import android.hardware.*
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.roundToInt

class Compass : AppCompatActivity(), SensorEventListener {

    private lateinit var compassImage: ImageView
    private lateinit var directionText: TextView
    private lateinit var sensorManager: SensorManager
    private var accelerometerReading = FloatArray(3)
    private var magnetometerReading = FloatArray(3)
    private var rotationMatrix = FloatArray(9)
    private var orientationAngles = FloatArray(3)

    // Variables to track the last shown direction to avoid repeated toasts
    private var lastDirection: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_compass)

        compassImage = findViewById(R.id.compassImageView)
        directionText = findViewById(R.id.directionTextView)

        // SensorManager to access the device's sensors
        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
    }

    override fun onResume() {
        super.onResume()

        // Register the listeners for accelerometer and magnetometer
        sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)?.also { accelerometer ->
            sensorManager.registerListener(this, accelerometer, SensorManager.SENSOR_DELAY_UI)
        }
        sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD)?.also { magneticField ->
            sensorManager.registerListener(this, magneticField, SensorManager.SENSOR_DELAY_UI)
        }
    }

    override fun onPause() {
        super.onPause()
        // Unregister listeners to save battery when the activity is paused
        sensorManager.unregisterListener(this)
    }

    override fun onSensorChanged(event: SensorEvent) {
        if (event.sensor.type == Sensor.TYPE_ACCELEROMETER) {
            System.arraycopy(event.values, 0, accelerometerReading, 0, accelerometerReading.size)
        } else if (event.sensor.type == Sensor.TYPE_MAGNETIC_FIELD) {
            System.arraycopy(event.values, 0, magnetometerReading, 0, magnetometerReading.size)
        }

        // Compute rotation matrix and orientation angles
        val success = SensorManager.getRotationMatrix(rotationMatrix, null, accelerometerReading, magnetometerReading)
        if (success) {
            SensorManager.getOrientation(rotationMatrix, orientationAngles)

            // Get the azimuth (rotation around the Z-axis) in degrees
            val azimuthInRadians = orientationAngles[0]
            val azimuthInDegrees = Math.toDegrees(azimuthInRadians.toDouble()).toFloat()
            val degree = azimuthInDegrees.roundToInt()

            // Update the UI with the direction
            compassImage.rotation = -degree.toFloat()

            // Set the direction text
            val direction = getDirectionText(degree)
            directionText.text = direction

            // Show toast messages based on the direction (East for sunrise, West for sunset)
            showSunDirectionToast(degree)
        }
    }

    private fun getDirectionText(degree: Int): String {
        return when (degree) {
            in 0..22 -> "N"
            in 23..67 -> "NE"
            in 68..112 -> "E"  // East (Sunrise)
            in 113..157 -> "SE"
            in 158..202 -> "S"
            in 203..247 -> "SW"
            in 248..292 -> "W"  // West (Sunset)
            in 293..337 -> "NW"
            else -> "N"
        }
    }

    private fun showSunDirectionToast(degree: Int) {
        when (degree) {
            in 68..112 -> {
                if (lastDirection != "E") {
                    Toast.makeText(this, "You are now facing the sunrise direction", Toast.LENGTH_SHORT).show()
                    lastDirection = "E"
                }
            }
            in 248..292 -> {
                if (lastDirection != "W") {
                    Toast.makeText(this, "You are facing the sunset direction", Toast.LENGTH_SHORT).show()
                    lastDirection = "W"
                }
            }
            else -> {
                // Reset the last direction to allow new toasts when returning to East or West
                lastDirection = null
            }
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
        // We don't need to handle this for now
    }
}

