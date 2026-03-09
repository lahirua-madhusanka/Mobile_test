package com.example.match_mind

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun validate_withValidInputs_returnsSuccess() {
        val result = LoginValidator.validate("player@example.com", "secret1")

        assertTrue(result.isValid)
        assertNull(result.emailError)
        assertNull(result.passwordError)
    }

    @Test
    fun validate_withInvalidEmail_returnsEmailError() {
        val result = LoginValidator.validate("player", "secret1")

        assertEquals("Enter a valid email", result.emailError)
    }

    @Test
    fun validate_withShortPassword_returnsPasswordError() {
        val result = LoginValidator.validate("player@example.com", "123")

        assertEquals("Password must be at least 6 characters", result.passwordError)
    }
}