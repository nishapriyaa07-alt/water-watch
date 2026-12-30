package com.example.waterwatch.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.waterwatch.data.local.entity.SupplyScheduleEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SupplyScheduleDao {
    @Query("SELECT * FROM supply_schedules WHERE zoneName = :zone OR :zone = 'All Zones' OR :zone = ''")
    fun getSchedulesByZone(zone: String): Flow<List<SupplyScheduleEntity>>

    @Query("SELECT COUNT(*) FROM supply_schedules")
    suspend fun getCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSchedules(schedules: List<SupplyScheduleEntity>)

    @Query("DELETE FROM supply_schedules")
    suspend fun clearSchedules()
}
