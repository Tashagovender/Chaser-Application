package com.example.chaser

import android.content.Intent
import android.os.AsyncTask
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatDelegate
import com.example.chaser.R.id.btnEvent
import com.example.chaser.R.id.buttonImage
import com.example.chaser.R.id.viewMap
import org.json.JSONObject
import java.net.URL

class MainActivity2 : AppCompatActivity() {

    lateinit var locationInput: EditText
    lateinit var fetchWeatherButton: Button
    lateinit var imageButton: Button
    lateinit var eventButton:Button
    lateinit var settings:ImageView


    val API: String = "779fda36b06e93c098a033f4fd8f68c5" // Your API key

    lateinit var sunriseTextView: TextView
    lateinit var sunsetTextView: TextView
    lateinit var windTextView: TextView
    lateinit var mapbutton:Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        // Initialize views

        locationInput = findViewById(R.id.locationInput)
        fetchWeatherButton = findViewById(R.id.fetchWeatherButton)
        sunriseTextView = findViewById(R.id.sunrise)
        sunsetTextView = findViewById(R.id.sunset)
        windTextView = findViewById(R.id.Wind)
        imageButton= findViewById(buttonImage)
        mapbutton=findViewById(viewMap)
        eventButton=findViewById(btnEvent)
        settings=findViewById(R.id.settingsimage)



        // Set click listener for the button
        fetchWeatherButton.setOnClickListener {
            val city = locationInput.text.toString()
            if (city.isNotEmpty()) {
                WeatherTask().execute(city)
            }
        }
        // Set click listener for the image button

        // Set click listener for the map button
       mapbutton.setOnClickListener {
            val intent = Intent(this, Places::class.java)
            startActivity(intent)
        }
        eventButton.setOnClickListener {
            val intent = Intent(this, Compass::class.java)
            startActivity(intent)
        }
        imageButton.setOnClickListener {
            val intent = Intent(this, ImageStorageActivity::class.java)
            startActivity(intent)
        }
        settings.setOnClickListener {
            val intent = Intent(this, Settings::class.java)
            startActivity(intent)
        }


    }







    // AsyncTask to fetch weather data
    inner class WeatherTask : AsyncTask<String, Void, String>() {
        override fun doInBackground(vararg params: String?): String? {
            val city = params[0] ?: return null
            var response: String?
            try {
                response = URL("https://api.openweathermap.org/data/2.5/weather?q=$city&units=metric&appid=$API").readText(Charsets.UTF_8)
            } catch (e: Exception) {
                response = null
            }
            return response
        }

        override fun onPostExecute(result: String?) {
            super.onPostExecute(result)
            try {
                // Parse the weather data JSON
                val jsonObj = JSONObject(result)
                val sys = jsonObj.getJSONObject("sys")
                val wind = jsonObj.getJSONObject("wind")

                // Extract sunrise, sunset, and wind information
                val sunrise = sys.getLong("sunrise")
                val sunset = sys.getLong("sunset")
                val windSpeed = wind.getString("speed")

                // Convert Unix time to human-readable format
                val sunriseTime = java.text.SimpleDateFormat("hh:mm a", java.util.Locale.ENGLISH)
                    .format(java.util.Date(sunrise * 1000))
                val sunsetTime = java.text.SimpleDateFormat("hh:mm a", java.util.Locale.ENGLISH)
                    .format(java.util.Date(sunset * 1000))

                // Update the TextViews with weather data
                sunriseTextView.text = sunriseTime
                sunsetTextView.text = sunsetTime
                windTextView.text = "$windSpeed m/s"
            } catch (e: Exception) {
                Log.e("Weather", "Failed to parse weather data", e)
            }
        }
    }
}