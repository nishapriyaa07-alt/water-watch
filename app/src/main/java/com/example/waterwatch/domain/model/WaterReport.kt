package com.example.waterwatch.domain.model

enum class ReportStatus {
    SUBMITTED,
    UNDER_INVESTIGATION,
    WORK_IN_PROGRESS,
    RESOLVED,
    REJECTED
}

data class WaterReport(
    val id: String,
    val userId: String,
    val issueType: String,
    val description: String,
    val zone: String,
    val address: String,
    val status: ReportStatus,
    val timestamp: String,
    val urgencyLevel: String,
    val trackingCode: String,
    val photoUrl: String? = null,
    val responseNotes: String? = null
)
