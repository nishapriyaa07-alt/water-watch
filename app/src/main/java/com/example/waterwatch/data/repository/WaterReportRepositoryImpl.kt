package com.example.waterwatch.data.repository

import com.example.waterwatch.core.common.Resource
import com.example.waterwatch.data.local.dao.TankerRequestDao
import com.example.waterwatch.data.local.dao.WaterReportDao
import com.example.waterwatch.data.mapper.toDomain
import com.example.waterwatch.data.mapper.toEntity
import com.example.waterwatch.domain.model.ReportStatus
import com.example.waterwatch.domain.model.TankerRequest
import com.example.waterwatch.domain.model.TankerRequestStatus
import com.example.waterwatch.domain.model.WaterReport
import com.example.waterwatch.domain.repository.WaterReportRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WaterReportRepositoryImpl @Inject constructor(
    private val waterReportDao: WaterReportDao,
    private val tankerRequestDao: TankerRequestDao
) : WaterReportRepository {

    private suspend fun ensureReportsSeeded() {
        if (waterReportDao.getCount() == 0) {
            // Development fallback seed until a real backend API is connected.
            waterReportDao.insertReports(MockWaterWatchDataSource.mockReports.map { it.toEntity() })
        }
    }

    private suspend fun ensureTankersSeeded() {
        if (tankerRequestDao.getCount() == 0) {
            // Development fallback seed until a real backend API is connected.
            tankerRequestDao.insertRequests(MockWaterWatchDataSource.mockTankerRequests.map { it.toEntity() })
        }
    }

    override suspend fun submitReport(
        issueType: String,
        description: String,
        zone: String,
        address: String,
        urgencyLevel: String,
        photoUrl: String?
    ): Resource<WaterReport> {
        return try {
            delay(400)
            val newReport = WaterReport(
                id = "rep_${System.currentTimeMillis()}",
                userId = MockWaterWatchDataSource.mockUser.id,
                issueType = issueType,
                description = description,
                zone = zone,
                address = address,
                status = ReportStatus.SUBMITTED,
                timestamp = "Just now",
                urgencyLevel = urgencyLevel,
                trackingCode = "WR-${(10000..99999).random()}",
                photoUrl = photoUrl,
                responseNotes = "Report logged into system. Dispatch team notified."
            )
            waterReportDao.insertReport(newReport.toEntity())
            Resource.Success(newReport)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to submit report")
        }
    }

    override fun getUserReports(): Flow<Resource<List<WaterReport>>> = flow {
        emit(Resource.Loading())
        ensureReportsSeeded()
        emitAll(
            waterReportDao.getUserReports().map { entities ->
                Resource.Success(entities.map { it.toDomain() }) as Resource<List<WaterReport>>
            }
        )
    }.catch { e ->
        emit(Resource.Error(e.message ?: "Failed to load reports"))
    }

    override suspend fun requestTanker(
        capacityLiters: Int,
        deliveryAddress: String,
        zone: String,
        scheduledDate: String,
        timeSlot: String,
        contactPhone: String
    ): Resource<TankerRequest> {
        return try {
            delay(400)
            val newRequest = TankerRequest(
                id = "tnk_${System.currentTimeMillis()}",
                userId = MockWaterWatchDataSource.mockUser.id,
                capacityLiters = capacityLiters,
                deliveryAddress = deliveryAddress,
                zone = zone,
                scheduledDate = scheduledDate,
                timeSlot = timeSlot,
                contactPhone = contactPhone,
                status = TankerRequestStatus.CONFIRMED,
                driverContact = "+1 (555) 321-7654 (Dispatch Desk)",
                estimatedArrival = "Approx 45 mins"
            )
            tankerRequestDao.insertRequest(newRequest.toEntity())
            Resource.Success(newRequest)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to request water tanker")
        }
    }

    override fun getTankerRequests(): Flow<Resource<List<TankerRequest>>> = flow {
        emit(Resource.Loading())
        ensureTankersSeeded()
        emitAll(
            tankerRequestDao.getTankerRequests().map { entities ->
                Resource.Success(entities.map { it.toDomain() }) as Resource<List<TankerRequest>>
            }
        )
    }.catch { e ->
        emit(Resource.Error(e.message ?: "Failed to load tanker requests"))
    }
}
