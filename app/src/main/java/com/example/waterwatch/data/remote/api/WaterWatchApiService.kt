package com.example.waterwatch.data.remote.api

import com.example.waterwatch.data.remote.dto.AuthResponseDto
import com.example.waterwatch.data.remote.dto.LoginRequestDto
import com.example.waterwatch.data.remote.dto.NotificationDto
import com.example.waterwatch.data.remote.dto.RegisterRequestDto
import com.example.waterwatch.data.remote.dto.WaterReportDto
import com.example.waterwatch.data.remote.dto.WaterScheduleDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface WaterWatchApiService {

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequestDto): Response<AuthResponseDto>

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequestDto): Response<AuthResponseDto>

    @GET("schedules")
    suspend fun getSchedules(@Query("zone") zone: String): Response<List<WaterScheduleDto>>

    @GET("notifications")
    suspend fun getNotifications(): Response<List<NotificationDto>>

    @POST("reports")
    suspend fun submitReport(@Body report: WaterReportDto): Response<WaterReportDto>

    @GET("reports")
    suspend fun getUserReports(): Response<List<WaterReportDto>>
}
