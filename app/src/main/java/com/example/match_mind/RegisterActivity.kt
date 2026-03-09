package com.example.match_mind

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val registerButton: Button = findViewById(R.id.registerButton)
        val loginLink: TextView = findViewById(R.id.loginLink)

        registerButton.setOnClickListener {
            // Placeholder for registration logic
            Toast.makeText(this, getString(R.string.registration_success), Toast.LENGTH_SHORT).show()
            finish() // Go back to login
        }

        loginLink.setOnClickListener {
            finish() // Go back to login
        }
    }
}
