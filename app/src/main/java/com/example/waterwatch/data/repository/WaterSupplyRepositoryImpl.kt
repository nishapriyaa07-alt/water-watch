package com.example.waterwatch.data.repository

import com.example.waterwatch.core.common.Resource
import com.example.waterwatch.data.local.dao.SupplyScheduleDao
import com.example.waterwatch.data.mapper.toDomain
import com.example.waterwatch.data.mapper.toEntity
import com.example.waterwatch.domain.model.SupplyStatus
import com.example.waterwatch.domain.model.WaterSupplySchedule
import com.example.waterwatch.domain.model.WaterUsage
import com.example.waterwatch.domain.repository.WaterSupplyRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WaterSupplyRepositoryImpl @Inject constructor(
    private val scheduleDao: SupplyScheduleDao
) : WaterSupplyRepository {

    private suspend fun ensureSeeded() {
        if (scheduleDao.getCount() == 0) {
            // Development fallback seed until a real backend API is connected.
            scheduleDao.insertSchedules(MockWaterWatchDataSource.mockSchedules.map { it.toEntity() })
        }
    }

    override fun getSchedules(zone: String): Flow<Resource<List<WaterSupplySchedule>>> = flow {
        emit(Resource.Loading())
        ensureSeeded()
        val queryZone = if (zone.isBlank()) "All Zones" else zone
        emitAll(
            scheduleDao.getSchedulesByZone(queryZone).map { entities ->
                Resource.Success(entities.map { it.toDomain() }) as Resource<List<WaterSupplySchedule>>
            }
        )
    }.catch { e ->
        emit(Resource.Error(e.message ?: "Failed to load water supply schedules"))
    }

    override fun getActiveSupply(zone: String): Flow<Resource<WaterSupplySchedule?>> = flow {
        emit(Resource.Loading())
        ensureSeeded()
        emitAll(
            scheduleDao.getSchedulesByZone("All Zones").map { entities ->
                val domain = entities.map { it.toDomain() }
                val active = domain.firstOrNull {
                    it.status == SupplyStatus.ACTIVE &&
                        (zone.isBlank() || zone == "All Zones" || it.zoneName.equals(zone, ignoreCase = true))
                } ?: domain.firstOrNull { it.status == SupplyStatus.ACTIVE }
                Resource.Success(active) as Resource<WaterSupplySchedule?>
            }
        )
    }.catch { e ->
        emit(Resource.Error(e.message ?: "Failed to load active supply status"))
    }

    override fun getUpcomingSchedules(zone: String): Flow<Resource<List<WaterSupplySchedule>>> = flow {
        emit(Resource.Loading())
        ensureSeeded()
        val queryZone = if (zone.isBlank()) "All Zones" else zone
        emitAll(
            scheduleDao.getSchedulesByZone(queryZone).map { entities ->
                val upcoming = entities.map { it.toDomain() }
                    .filter { it.status == SupplyStatus.UPCOMING }
                Resource.Success(upcoming) as Resource<List<WaterSupplySchedule>>
            }
        )
    }.catch { e ->
        emit(Resource.Error(e.message ?: "Failed to load upcoming schedules"))
    }

    override fun getWaterUsageSummary(): Flow<Resource<WaterUsage>> = flow {
        emit(Resource.Loading())
        emit(Resource.Success(MockWaterWatchDataSource.mockWaterUsage))
    }

    override suspend fun refreshSchedules(): Resource<Unit> {
        return try {
            val entities = MockWaterWatchDataSource.mockSchedules.map { it.toEntity() }
            scheduleDao.insertSchedules(entities)
            Resource.Success(Unit)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Unable to refresh schedules")
        }
    }
}
