package com.example.waterwatch.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.waterwatch.data.local.entity.WaterReportEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WaterReportDao {
    @Query("SELECT * FROM water_reports ORDER BY id DESC")
    fun getUserReports(): Flow<List<WaterReportEntity>>

    @Query("SELECT COUNT(*) FROM water_reports")
    suspend fun getCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReport(report: WaterReportEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReports(reports: List<WaterReportEntity>)
}
