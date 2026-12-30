package com.example.waterwatch.domain.usecase

import com.example.waterwatch.core.common.Resource
import com.example.waterwatch.core.validation.FormValidator
import com.example.waterwatch.domain.model.WaterReport
import com.example.waterwatch.domain.repository.WaterReportRepository
import javax.inject.Inject

class SubmitWaterReportUseCase @Inject constructor(
    private val repository: WaterReportRepository
) {
    suspend fun execute(
        issueType: String,
        description: String,
        zone: String,
        address: String,
        urgencyLevel: String,
        photoUrl: String? = null
    ): Resource<WaterReport> {
        val issueValid = FormValidator.validateField("Issue Type", issueType)
        if (!issueValid.isValid) return Resource.Error(issueValid.errorMessage!!)

        val descValid = FormValidator.validateField("Description", description)
        if (!descValid.isValid) return Resource.Error(descValid.errorMessage!!)

        val addressValid = FormValidator.validateAddress(address)
        if (!addressValid.isValid) return Resource.Error(addressValid.errorMessage!!)

        return repository.submitReport(
            issueType = issueType,
            description = description.trim(),
            zone = zone,
            address = address.trim(),
            urgencyLevel = urgencyLevel,
            photoUrl = photoUrl
        )
    }
}
