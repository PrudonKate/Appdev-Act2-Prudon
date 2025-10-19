package com.example.appdev_act2_prudon

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Set the layout for this activity
        setContentView(R.layout.activity_welcome)

        // Fetch the username passed from LoginActivity
        val username = intent.getStringExtra("username") ?: "Guest"

        // Find the TextView in the layout
        val welcomeTextView = findViewById<TextView>(R.id.welcomeTextView)

        // Set the dynamic welcome message
        welcomeTextView.text = "Welcome, $username!"
    }
}