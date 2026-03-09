package com.example.match_mind

private const val MIN_PASSWORD_LENGTH = 6
private val EMAIL_REGEX = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")

data class LoginValidationResult(
    val emailError: String? = null,
    val passwordError: String? = null
) {
    val isValid: Boolean
        get() = emailError == null && passwordError == null
}

object LoginValidator {
    fun validate(email: String, password: String): LoginValidationResult {
        val normalizedEmail = email.trim()

        val emailError = when {
            normalizedEmail.isBlank() -> "Email is required"
            !EMAIL_REGEX.matches(normalizedEmail) -> "Enter a valid email"
            else -> null
        }

        val passwordError = when {
            password.isBlank() -> "Password is required"
            password.length < MIN_PASSWORD_LENGTH -> "Password must be at least $MIN_PASSWORD_LENGTH characters"
            else -> null
        }

        return LoginValidationResult(emailError = emailError, passwordError = passwordError)
    }
}

