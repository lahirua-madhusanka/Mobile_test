package com.example.match_mind

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {

    private lateinit var emailInputLayout: TextInputLayout
    private lateinit var passwordInputLayout: TextInputLayout
    private lateinit var emailEditText: TextInputEditText
    private lateinit var passwordEditText: TextInputEditText
    private lateinit var loginButton: Button
    private lateinit var registerLink: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        emailInputLayout = findViewById(R.id.emailInputLayout)
        passwordInputLayout = findViewById(R.id.passwordInputLayout)
        emailEditText = findViewById(R.id.emailEditText)
        passwordEditText = findViewById(R.id.passwordEditText)
        loginButton = findViewById(R.id.loginButton)
        registerLink = findViewById(R.id.registerLink)

        emailEditText.doAfterTextChanged {
            emailInputLayout.error = null
            updateButtonState()
        }

        passwordEditText.doAfterTextChanged {
            passwordInputLayout.error = null
            updateButtonState()
        }

        loginButton.setOnClickListener {
            submitLogin()
        }

        registerLink.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }

        updateButtonState()
    }

    private fun submitLogin() {
        val email = emailEditText.text?.toString().orEmpty()
        val password = passwordEditText.text?.toString().orEmpty()
        val result = LoginValidator.validate(email = email, password = password)

        emailInputLayout.error = result.emailError
        passwordInputLayout.error = result.passwordError

        if (result.isValid) {
            Toast.makeText(this, getString(R.string.login_success), Toast.LENGTH_SHORT).show()
        }
    }

    private fun updateButtonState() {
        val hasEmail = !emailEditText.text.isNullOrBlank()
        val hasPassword = !passwordEditText.text.isNullOrBlank()
        loginButton.isEnabled = hasEmail && hasPassword
    }
}
