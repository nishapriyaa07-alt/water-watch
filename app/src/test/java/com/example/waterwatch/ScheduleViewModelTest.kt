package com.example.waterwatch

import com.example.waterwatch.core.common.Resource
import com.example.waterwatch.data.repository.MockWaterWatchDataSource
import com.example.waterwatch.domain.repository.WaterSupplyRepository
import com.example.waterwatch.presentation.viewmodel.ScheduleViewModel
import io.mockk.coEvery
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
class ScheduleViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var repository: WaterSupplyRepository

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
    fun init_loadsAllZonesSchedules() = runTest {
        every { repository.getSchedules("All Zones") } returns flowOf(
            Resource.Loading(),
            Resource.Success(MockWaterWatchDataSource.mockSchedules)
        )

        val viewModel = ScheduleViewModel(repository)
        advanceUntilIdle()

        assertFalse(viewModel.uiState.value.isLoading)
        assertEquals(MockWaterWatchDataSource.mockSchedules.size, viewModel.uiState.value.schedules.size)
    }

    @Test
    fun onZoneSelected_filtersSchedules() = runTest {
        val zone1 = "Zone 1 - Blue Bay Harbour"
        val zone1Schedules = MockWaterWatchDataSource.mockSchedules.filter { it.zoneName == zone1 }

        every { repository.getSchedules("All Zones") } returns flowOf(
            Resource.Success(MockWaterWatchDataSource.mockSchedules)
        )
        every { repository.getSchedules(zone1) } returns flowOf(
            Resource.Success(zone1Schedules)
        )
        coEvery { repository.refreshSchedules() } returns Resource.Success(Unit)

        val viewModel = ScheduleViewModel(repository)
        advanceUntilIdle()

        viewModel.onZoneSelected(zone1)
        advanceUntilIdle()

        assertEquals(zone1, viewModel.uiState.value.selectedZone)
        assertEquals(zone1Schedules.size, viewModel.uiState.value.schedules.size)
    }
}
