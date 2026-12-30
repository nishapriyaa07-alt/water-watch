package com.example.waterwatch.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.waterwatch.data.local.entity.TankerRequestEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TankerRequestDao {
    @Query("SELECT * FROM tanker_requests ORDER BY id DESC")
    fun getTankerRequests(): Flow<List<TankerRequestEntity>>

    @Query("SELECT COUNT(*) FROM tanker_requests")
    suspend fun getCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRequest(request: TankerRequestEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRequests(requests: List<TankerRequestEntity>)
}
