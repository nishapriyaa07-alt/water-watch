package com.example.waterwatch

import com.example.waterwatch.core.validation.FormValidator
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FormValidatorTest {

    @Test
    fun validEmail_returnsTrue() {
        val result = FormValidator.validateEmail("test.user@example.com")
        assertTrue(result.isValid)
    }

    @Test
    fun emptyEmail_returnsFalse() {
        val result = FormValidator.validateEmail("")
        assertFalse(result.isValid)
    }

    @Test
    fun shortPassword_returnsFalse() {
        val result = FormValidator.validatePassword("12345")
        assertFalse(result.isValid)
    }

    @Test
    fun validPassword_returnsTrue() {
        val result = FormValidator.validatePassword("secret123")
        assertTrue(result.isValid)
    }

    @Test
    fun matchingPasswords_returnsTrue() {
        val result = FormValidator.validateConfirmPassword("password123", "password123")
        assertTrue(result.isValid)
    }

    @Test
    fun mismatchPasswords_returnsFalse() {
        val result = FormValidator.validateConfirmPassword("password123", "password456")
        assertFalse(result.isValid)
    }

    @Test
    fun validPhone_returnsTrue() {
        val result = FormValidator.validatePhone("5552345678")
        assertTrue(result.isValid)
    }
}
