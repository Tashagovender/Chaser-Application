package com.example.chaser

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth

class Login : AppCompatActivity() {
    lateinit var edEmail: TextInputEditText
    lateinit var edPassword: TextInputEditText
    lateinit var buttonLogin: Button
    //firebase
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        edEmail=findViewById(R.id.email)
        edPassword=findViewById(R.id.password)
        buttonLogin=findViewById(R.id.btn_login)
        //initialize firebase
        FirebaseApp.initializeApp(this)
        auth = FirebaseAuth.getInstance()

        //btn click
        buttonLogin.setOnClickListener {
            val email = edEmail.text.toString().trim()
            val password = edPassword.text.toString().trim()

            //error checks
            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Enter valid details",
                    Toast.LENGTH_SHORT).show()
            } else {
                loginUser(email, password)
            }
        }

    }//on create ends
    //method
    private fun loginUser(email: String, password: String) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    Toast.makeText(this, "You are now logged in",
                        Toast.LENGTH_SHORT).show()
                    // Navigate to MainActivity only if login is successful
                    val intent = Intent(this@Login,
                        MainActivity2::class.java)
                    startActivity(intent)
                } else {
                    Toast.makeText(this, "Login Failed",
                        Toast.LENGTH_SHORT).show()
                }
            }
    }
}