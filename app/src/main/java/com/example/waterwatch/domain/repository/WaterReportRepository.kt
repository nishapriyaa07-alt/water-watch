package com.example.waterwatch.domain.repository

import com.example.waterwatch.core.common.Resource
import com.example.waterwatch.domain.model.TankerRequest
import com.example.waterwatch.domain.model.WaterReport
import kotlinx.coroutines.flow.Flow

interface WaterReportRepository {
    suspend fun submitReport(
        issueType: String,
        description: String,
        zone: String,
        address: String,
        urgencyLevel: String,
        photoUrl: String?
    ): Resource<WaterReport>

    fun getUserReports(): Flow<Resource<List<WaterReport>>>

    suspend fun requestTanker(
        capacityLiters: Int,
        deliveryAddress: String,
        zone: String,
        scheduledDate: String,
        timeSlot: String,
        contactPhone: String
    ): Resource<TankerRequest>

    fun getTankerRequests(): Flow<Resource<List<TankerRequest>>>
}
