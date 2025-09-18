package com.example.chaser

import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import java.io.File
import java.io.FileOutputStream

class ImageStorageActivity : AppCompatActivity() {
    private lateinit var imageView: ImageView
    private lateinit var buttonUpload: Button
    private lateinit var buttonSave: Button
    private lateinit var buttonDelete: Button
    private lateinit var textViewImageCount: TextView
    private var selectedImageUri: Uri? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_image_storage)

        imageView = findViewById(R.id.imageView)
        buttonUpload = findViewById(R.id.buttonUpload)
        buttonSave = findViewById(R.id.buttonSave)
        buttonDelete = findViewById(R.id.buttonDelete)
        textViewImageCount = findViewById(R.id.textViewImageCount)

        buttonUpload.setOnClickListener {
            pickImageFromGallery()
        }

        buttonSave.setOnClickListener {
            selectedImageUri?.let {
                saveImageToInternalStorage(it)
                updateImageCount()
            }
        }

        buttonDelete.setOnClickListener {
            deleteAllImagesFromInternalStorage()
            updateImageCount()
        }

        // Update image count on startup
        updateImageCount()
    }

    private fun pickImageFromGallery() {
        val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
        startActivityForResult(intent, 1000)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 1000 && resultCode == Activity.RESULT_OK) {
            selectedImageUri = data?.data
            imageView.setImageURI(selectedImageUri)
        }
    }

    private fun saveImageToInternalStorage(imageUri: Uri) {
        val bitmap = MediaStore.Images.Media.getBitmap(this.contentResolver, imageUri)
        try {
            // Generate a unique file name based on the current timestamp
            val fileName = "image_${System.currentTimeMillis()}.jpg"
            val file = File(filesDir, fileName)
            val outputStream = FileOutputStream(file)
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStream)
            outputStream.flush()
            outputStream.close()

            // Show Toast message after saving the image
            Toast.makeText(this, "You viewed a sunrise or sunset, now treat yourself!", Toast.LENGTH_LONG).show()

        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(this, "Failed to save image.", Toast.LENGTH_SHORT).show()
        }
    }

    private fun updateImageCount() {
        // Get all files in the internal storage directory
        val files = filesDir.listFiles { file -> file.name.endsWith(".jpg") }
        // Update the TextView with the count of images
        textViewImageCount.text = "Total images: ${files?.size ?: 0}"
    }

    private fun deleteAllImagesFromInternalStorage() {
        val files = filesDir.listFiles { file -> file.name.endsWith(".jpg") }
        files?.forEach { file ->
            file.delete()
        }
        imageView.setImageResource(R.drawable.screen) // Reset the image view
    }

    private fun loadImagesFromInternalStorage() {
        // You could implement this to load all images if needed.
        // Right now, we're focusing on showing image count.
    }
}

