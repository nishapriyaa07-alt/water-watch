package com.example.waterwatch.data.mapper

import com.example.waterwatch.data.local.entity.NotificationEntity
import com.example.waterwatch.data.local.entity.SupplyScheduleEntity
import com.example.waterwatch.data.local.entity.TankerRequestEntity
import com.example.waterwatch.data.local.entity.UserEntity
import com.example.waterwatch.data.local.entity.WaterReportEntity
import com.example.waterwatch.domain.model.NotificationCategory
import com.example.waterwatch.domain.model.NotificationItem
import com.example.waterwatch.domain.model.ReportStatus
import com.example.waterwatch.domain.model.SupplyStatus
import com.example.waterwatch.domain.model.TankerRequest
import com.example.waterwatch.domain.model.TankerRequestStatus
import com.example.waterwatch.domain.model.User
import com.example.waterwatch.domain.model.WaterReport
import com.example.waterwatch.domain.model.WaterSupplySchedule

// User Mappers
fun UserEntity.toDomain(): User = User(
    id = id,
    fullName = fullName,
    email = email,
    phone = phone,
    address = address,
    zone = zone,
    customerId = customerId,
    meterNumber = meterNumber,
    profileImageUri = profileImageUri,
    isNotificationsEnabled = isNotificationsEnabled,
    isDarkMode = isDarkMode
)

fun User.toEntity(): UserEntity = UserEntity(
    id = id,
    fullName = fullName,
    email = email,
    phone = phone,
    address = address,
    zone = zone,
    customerId = customerId,
    meterNumber = meterNumber,
    profileImageUri = profileImageUri,
    isNotificationsEnabled = isNotificationsEnabled,
    isDarkMode = isDarkMode
)

// Schedule Mappers
fun SupplyScheduleEntity.toDomain(): WaterSupplySchedule = WaterSupplySchedule(
    id = id,
    zoneName = zoneName,
    title = title,
    startTime = startTime,
    endTime = endTime,
    date = date,
    status = runCatching { SupplyStatus.valueOf(status) }.getOrDefault(SupplyStatus.UPCOMING),
    pressureLevel = pressureLevel,
    reservoirSource = reservoirSource,
    durationHours = durationHours,
    description = description
)

fun WaterSupplySchedule.toEntity(): SupplyScheduleEntity = SupplyScheduleEntity(
    id = id,
    zoneName = zoneName,
    title = title,
    startTime = startTime,
    endTime = endTime,
    date = date,
    status = status.name,
    pressureLevel = pressureLevel,
    reservoirSource = reservoirSource,
    durationHours = durationHours,
    description = description
)

// Notification Mappers
fun NotificationEntity.toDomain(): NotificationItem = NotificationItem(
    id = id,
    title = title,
    message = message,
    timestamp = timestamp,
    category = runCatching { NotificationCategory.valueOf(category) }.getOrDefault(NotificationCategory.ANNOUNCEMENT),
    isRead = isRead,
    isUrgent = isUrgent,
    zone = zone
)

fun NotificationItem.toEntity(): NotificationEntity = NotificationEntity(
    id = id,
    title = title,
    message = message,
    timestamp = timestamp,
    category = category.name,
    isRead = isRead,
    isUrgent = isUrgent,
    zone = zone
)

// Water Report Mappers
fun WaterReportEntity.toDomain(): WaterReport = WaterReport(
    id = id,
    userId = userId,
    issueType = issueType,
    description = description,
    zone = zone,
    address = address,
    status = runCatching { ReportStatus.valueOf(status) }.getOrDefault(ReportStatus.SUBMITTED),
    timestamp = timestamp,
    urgencyLevel = urgencyLevel,
    trackingCode = trackingCode,
    photoUrl = photoUrl,
    responseNotes = responseNotes
)

fun WaterReport.toEntity(): WaterReportEntity = WaterReportEntity(
    id = id,
    userId = userId,
    issueType = issueType,
    description = description,
    zone = zone,
    address = address,
    status = status.name,
    timestamp = timestamp,
    urgencyLevel = urgencyLevel,
    trackingCode = trackingCode,
    photoUrl = photoUrl,
    responseNotes = responseNotes
)

// Tanker Request Mappers
fun TankerRequestEntity.toDomain(): TankerRequest = TankerRequest(
    id = id,
    userId = userId,
    capacityLiters = capacityLiters,
    deliveryAddress = deliveryAddress,
    zone = zone,
    scheduledDate = scheduledDate,
    timeSlot = timeSlot,
    contactPhone = contactPhone,
    status = runCatching { TankerRequestStatus.valueOf(status) }.getOrDefault(TankerRequestStatus.CONFIRMED),
    driverContact = driverContact,
    estimatedArrival = estimatedArrival
)

fun TankerRequest.toEntity(): TankerRequestEntity = TankerRequestEntity(
    id = id,
    userId = userId,
    capacityLiters = capacityLiters,
    deliveryAddress = deliveryAddress,
    zone = zone,
    scheduledDate = scheduledDate,
    timeSlot = timeSlot,
    contactPhone = contactPhone,
    status = status.name,
    driverContact = driverContact,
    estimatedArrival = estimatedArrival
)
