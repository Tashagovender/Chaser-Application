package com.example.chaser

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import org.osmdroid.config.Configuration
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import org.osmdroid.util.GeoPoint
import android.preference.PreferenceManager
import androidx.core.content.res.ResourcesCompat
import androidx.core.content.ContextCompat

class Places : AppCompatActivity() {

    private lateinit var mapView: MapView
    private lateinit var mapController: org.osmdroid.views.MapController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_places)

        // Initialize the map view
        mapView = findViewById(R.id.mapView)

        // Set up the map
        setUpMap()

        // Add points of interest
        addPointsOfInterest()
    }

    // Set up the map
    private fun setUpMap() {
        // Initialize the configuration
        val ctx = applicationContext
        Configuration.getInstance().load(ctx, PreferenceManager.getDefaultSharedPreferences(ctx))

        // Initialize the map controller
        mapController = mapView.controller as org.osmdroid.views.MapController

        // Enable multi-touch controls to allow for pinch zooming
        mapView.setMultiTouchControls(true)

        // Enable built-in gesture overlay to handle user interaction (scrolling, zooming, etc.)
        mapView.isTilesScaledToDpi = true // Optional: scales map tiles based on screen density (for smoother interaction)

        // Start point
        val startPoint = GeoPoint(-29.8587, 31.0218)
        mapController.setCenter(startPoint)

        // Set zoom limit
        mapController.setZoom(6.0)

        // Create a marker and set its position and icon
        val marker = Marker(mapView)
        marker.position = startPoint
        marker.icon = ResourcesCompat.getDrawable(
            resources,
            org.osmdroid.library.R.drawable.marker_default,
            null
        )

        // Add the marker to the map
        mapView.overlays.add(marker)

        // Optional: invalidate the map view to refresh the view
        mapView.invalidate()
    }

    // Method for points of interest
    private fun addPointsOfInterest() {
        // 3 points of interest --> nature reserves/game parks

        // 1st point
        val hotspot1 = Marker(mapView)
        hotspot1.position = GeoPoint(-25.344490, 131.035431)
        hotspot1.title = "Uluru-Kata Tjuta National Park,Australia"
        hotspot1.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
        hotspot1.icon =
            ContextCompat.getDrawable(this, org.osmdroid.library.R.drawable.marker_default)

        // 2nd point
        val hotspot2 = Marker(mapView)
        hotspot2.position = GeoPoint(-1.924992, 73.399658)
        hotspot2.title = "The Maldives"
        hotspot2.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
        hotspot2.icon =
            ContextCompat.getDrawable(this, org.osmdroid.library.R.drawable.marker_default)

        // 3rd point
        val hotspot3 = Marker(mapView)
        hotspot3.position = GeoPoint(-13.411593, 103.867416)
        hotspot3.title = "Angkor Park,Cambodia"
        hotspot3.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
        hotspot3.icon =
            ContextCompat.getDrawable(this, org.osmdroid.library.R.drawable.marker_default)

        val hotspot4 = Marker(mapView)
        hotspot3.position = GeoPoint(36.266033, -112.363808)
        hotspot3.title = "Grand Canyon National Park,USA"
        hotspot3.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
        hotspot3.icon =
            ContextCompat.getDrawable(this, org.osmdroid.library.R.drawable.marker_default)

        val hotspot5 = Marker(mapView)
        hotspot3.position = GeoPoint(-13.163068, -72.545128)
        hotspot3.title = "Mache Picchu,Peru"
        hotspot3.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
        hotspot3.icon =
            ContextCompat.getDrawable(this, org.osmdroid.library.R.drawable.marker_default)

        val hotspot6 = Marker(mapView)
        hotspot3.position = GeoPoint(-33.918861, 118.423300)
        hotspot3.title = "Cape Town,South Africa"
        hotspot3.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
        hotspot3.icon =
            ContextCompat.getDrawable(this, org.osmdroid.library.R.drawable.marker_default)

        val hotspot7 = Marker(mapView)
        hotspot3.position = GeoPoint(36.393154, 25.461510)
        hotspot3.title = "Santorini,Greece"
        hotspot3.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
        hotspot3.icon =
            ContextCompat.getDrawable(this, org.osmdroid.library.R.drawable.marker_default)

        val hotspot8 = Marker(mapView)
        hotspot3.position = GeoPoint(20.701283, -156.173325)
        hotspot3.title = "Haleakala National Park Hawaii,USA"
        hotspot3.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
        hotspot3.icon =
            ContextCompat.getDrawable(this, org.osmdroid.library.R.drawable.marker_default)

        val hotspot9 = Marker(mapView)
        hotspot3.position = GeoPoint(-24.727390, 15.342391)
        hotspot3.title = "Namib Naukluft National Park,Namibia "
        hotspot3.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
        hotspot3.icon =
            ContextCompat.getDrawable(this, org.osmdroid.library.R.drawable.marker_default)

        val hotspot10 = Marker(mapView)
        hotspot3.position = GeoPoint(-7.942965, 112.953186)
        hotspot3.title = "Mount Bromo,Java,Indonesia"
        hotspot3.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
        hotspot3.icon =
            ContextCompat.getDrawable(this, org.osmdroid.library.R.drawable.marker_default)


        // Now place the markers onto the map
        mapView.overlays.add(hotspot1)
        mapView.overlays.add(hotspot2)
        mapView.overlays.add(hotspot3)
        mapView.overlays.add(hotspot4)
        mapView.overlays.add(hotspot5)
        mapView.overlays.add(hotspot6)
        mapView.overlays.add(hotspot7)
        mapView.overlays.add(hotspot8)
        mapView.overlays.add(hotspot9)
        mapView.overlays.add(hotspot10)
        // Cache and refresh the map loads
        mapView.invalidate()
    }
}
