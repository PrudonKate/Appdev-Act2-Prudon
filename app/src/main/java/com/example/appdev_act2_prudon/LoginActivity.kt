package com.example.appdev_act2_prudon

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private val accounts = mapOf(
        "user1" to "pass1",
        "user2" to "pass2",
        "kesi" to "pass3"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            Log.d("LoginActivity", "onCreate started")
            setContentView(R.layout.activity_login)

            val usernameEditText = findViewById<EditText>(R.id.usernameEditText)
            val passwordEditText = findViewById<EditText>(R.id.passwordEditText)
            val loginButton = findViewById<Button>(R.id.loginButton)
            val errorTextView = findViewById<TextView>(R.id.errorTextView)

            Log.d("LoginActivity", "Views initialized")

            loginButton.setOnClickListener {
                val username = usernameEditText.text.toString()
                val password = passwordEditText.text.toString()

                Log.d("LoginActivity", "Button clicked, username: $username, password: $password")

                if (accounts[username] == password) {
                    errorTextView.visibility = TextView.GONE
                    val intent = Intent(this, WelcomeActivity::class.java)
                    intent.putExtra("username", username)
                    startActivity(intent)
                    finish()
                } else {
                    errorTextView.visibility = TextView.VISIBLE
                }
            }

        } catch (e: Exception) {
            Log.e("LoginActivity", "Error during onCreate", e)
        }
    }
}
