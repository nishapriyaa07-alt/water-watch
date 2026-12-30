package com.example.waterwatch

import com.example.waterwatch.core.common.Resource
import com.example.waterwatch.data.repository.MockWaterWatchDataSource
import com.example.waterwatch.domain.repository.NotificationRepository
import com.example.waterwatch.presentation.viewmodel.NotificationsViewModel
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class NotificationsViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var repository: NotificationRepository

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        repository = mockk()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun init_loadsNotifications() = runTest {
        every { repository.getNotifications() } returns flowOf(
            Resource.Loading(),
            Resource.Success(MockWaterWatchDataSource.mockNotifications)
        )

        val viewModel = NotificationsViewModel(repository)
        advanceUntilIdle()

        assertFalse(viewModel.uiState.value.isLoading)
        assertEquals(MockWaterWatchDataSource.mockNotifications.size, viewModel.uiState.value.notifications.size)
    }

    @Test
    fun markAsRead_delegatesToRepository() = runTest {
        every { repository.getNotifications() } returns flowOf(
            Resource.Success(MockWaterWatchDataSource.mockNotifications)
        )
        coEvery { repository.markAsRead("notif_1") } returns Resource.Success(Unit)

        val viewModel = NotificationsViewModel(repository)
        advanceUntilIdle()

        viewModel.markAsRead("notif_1")
        advanceUntilIdle()

        coVerify(exactly = 1) { repository.markAsRead("notif_1") }
    }
}
