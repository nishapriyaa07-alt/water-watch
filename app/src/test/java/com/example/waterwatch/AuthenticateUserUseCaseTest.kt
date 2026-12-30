package com.example.waterwatch

import com.example.waterwatch.core.common.Resource
import com.example.waterwatch.data.repository.MockWaterWatchDataSource
import com.example.waterwatch.domain.repository.AuthRepository
import com.example.waterwatch.domain.usecase.AuthenticateUserUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class AuthenticateUserUseCaseTest {

    private lateinit var authRepository: AuthRepository
    private lateinit var useCase: AuthenticateUserUseCase

    @Before
    fun setUp() {
        authRepository = mockk()
        useCase = AuthenticateUserUseCase(authRepository)
    }

    @Test
    fun login_withInvalidEmail_returnsErrorWithoutCallingRepository() = runTest {
        val result = useCase.login("not-an-email", "secret123")
        assertTrue(result is Resource.Error)
        coVerify(exactly = 0) { authRepository.login(any(), any()) }
    }

    @Test
    fun login_withShortPassword_returnsErrorWithoutCallingRepository() = runTest {
        val result = useCase.login("user@example.com", "123")
        assertTrue(result is Resource.Error)
        coVerify(exactly = 0) { authRepository.login(any(), any()) }
    }

    @Test
    fun login_withValidCredentials_trimsEmailAndDelegatesToRepository() = runTest {
        val expected = MockWaterWatchDataSource.mockUser
        coEvery { authRepository.login("user@example.com", "secret123") } returns Resource.Success(expected)

        val result = useCase.login("  user@example.com  ", "secret123")

        assertTrue(result is Resource.Success)
        assertEquals(expected, result.data)
        coVerify(exactly = 1) { authRepository.login("user@example.com", "secret123") }
    }

    @Test
    fun register_withMismatchedPasswords_returnsError() = runTest {
        val result = useCase.register(
            fullName = "Alex Morgan",
            email = "alex@example.com",
            phone = "5551234567",
            address = "742 Evergreen Terrace",
            zone = "Zone 1 - Blue Bay Harbour",
            password = "password1",
            confirmPassword = "password2"
        )
        assertTrue(result is Resource.Error)
        coVerify(exactly = 0) { authRepository.register(any(), any(), any(), any(), any(), any()) }
    }
}
