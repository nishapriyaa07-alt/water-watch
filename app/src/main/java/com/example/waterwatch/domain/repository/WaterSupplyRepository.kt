package com.example.waterwatch.domain.repository

import com.example.waterwatch.core.common.Resource
import com.example.waterwatch.domain.model.WaterSupplySchedule
import com.example.waterwatch.domain.model.WaterUsage
import kotlinx.coroutines.flow.Flow

interface WaterSupplyRepository {
    fun getSchedules(zone: String): Flow<Resource<List<WaterSupplySchedule>>>
    fun getActiveSupply(zone: String): Flow<Resource<WaterSupplySchedule?>>
    fun getUpcomingSchedules(zone: String): Flow<Resource<List<WaterSupplySchedule>>>
    fun getWaterUsageSummary(): Flow<Resource<WaterUsage>>
    suspend fun refreshSchedules(): Resource<Unit>
}
