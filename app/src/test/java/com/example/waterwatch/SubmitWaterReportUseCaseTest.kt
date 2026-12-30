package com.example.waterwatch

import com.example.waterwatch.core.common.Resource
import com.example.waterwatch.data.repository.MockWaterWatchDataSource
import com.example.waterwatch.domain.repository.WaterReportRepository
import com.example.waterwatch.domain.usecase.SubmitWaterReportUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class SubmitWaterReportUseCaseTest {

    private lateinit var repository: WaterReportRepository
    private lateinit var useCase: SubmitWaterReportUseCase

    @Before
    fun setUp() {
        repository = mockk()
        useCase = SubmitWaterReportUseCase(repository)
    }

    @Test
    fun execute_withBlankDescription_returnsError() = runTest {
        val result = useCase.execute(
            issueType = "Low Water Pressure",
            description = "   ",
            zone = "Zone 1 - Blue Bay Harbour",
            address = "742 Evergreen Terrace",
            urgencyLevel = "Medium"
        )
        assertTrue(result is Resource.Error)
        coVerify(exactly = 0) { repository.submitReport(any(), any(), any(), any(), any(), any()) }
    }

    @Test
    fun execute_withValidInput_submitsReport() = runTest {
        val sample = MockWaterWatchDataSource.mockReports.first()
        coEvery {
            repository.submitReport(any(), any(), any(), any(), any(), any())
        } returns Resource.Success(sample)

        val result = useCase.execute(
            issueType = sample.issueType,
            description = "No water since morning",
            zone = sample.zone,
            address = sample.address,
            urgencyLevel = sample.urgencyLevel
        )

        assertTrue(result is Resource.Success)
        coVerify(exactly = 1) {
            repository.submitReport(
                issueType = sample.issueType,
                description = "No water since morning",
                zone = sample.zone,
                address = sample.address,
                urgencyLevel = sample.urgencyLevel,
                photoUrl = null
            )
        }
    }
}
