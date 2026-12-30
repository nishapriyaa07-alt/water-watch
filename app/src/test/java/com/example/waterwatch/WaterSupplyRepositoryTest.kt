package com.example.waterwatch

import com.example.waterwatch.core.common.Resource
import com.example.waterwatch.data.repository.MockWaterWatchDataSource
import com.example.waterwatch.domain.model.SupplyStatus
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

class WaterSupplyRepositoryTest {

    @Test
    fun mockDataSource_containsActiveSupply() {
        val activeSchedule = MockWaterWatchDataSource.mockSchedules.find { it.status == SupplyStatus.ACTIVE }
        assertNotNull(activeSchedule)
        assertEquals("Zone 1 - Blue Bay Harbour", activeSchedule?.zoneName)
    }

    @Test
    fun mockUser_containsValidCustomerId() {
        val user = MockWaterWatchDataSource.mockUser
        assertEquals("Alex Morgan", user.fullName)
        assertTrue(user.customerId.startsWith("WW-"))
    }

    private fun assertTrue(condition: Boolean) {
        org.junit.Assert.assertTrue(condition)
    }
}
