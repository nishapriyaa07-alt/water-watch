package com.example.waterwatch.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.waterwatch.data.local.dao.NotificationDao
import com.example.waterwatch.data.local.dao.SupplyScheduleDao
import com.example.waterwatch.data.local.dao.TankerRequestDao
import com.example.waterwatch.data.local.dao.UserDao
import com.example.waterwatch.data.local.dao.WaterReportDao
import com.example.waterwatch.data.local.entity.NotificationEntity
import com.example.waterwatch.data.local.entity.SupplyScheduleEntity
import com.example.waterwatch.data.local.entity.TankerRequestEntity
import com.example.waterwatch.data.local.entity.UserEntity
import com.example.waterwatch.data.local.entity.WaterReportEntity

@Database(
    entities = [
        UserEntity::class,
        SupplyScheduleEntity::class,
        NotificationEntity::class,
        WaterReportEntity::class,
        TankerRequestEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class WaterWatchDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun supplyScheduleDao(): SupplyScheduleDao
    abstract fun notificationDao(): NotificationDao
    abstract fun waterReportDao(): WaterReportDao
    abstract fun tankerRequestDao(): TankerRequestDao
}
