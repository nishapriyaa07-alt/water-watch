package com.example.waterwatch.domain.usecase

import com.example.waterwatch.core.common.Resource
import com.example.waterwatch.domain.model.WaterSupplySchedule
import com.example.waterwatch.domain.repository.WaterSupplyRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetWaterSchedulesUseCase @Inject constructor(
    private val repository: WaterSupplyRepository
) {
    fun execute(zone: String): Flow<Resource<List<WaterSupplySchedule>>> {
        return repository.getSchedules(zone)
    }

    fun getActiveSupply(zone: String): Flow<Resource<WaterSupplySchedule?>> {
        return repository.getActiveSupply(zone)
    }
}
