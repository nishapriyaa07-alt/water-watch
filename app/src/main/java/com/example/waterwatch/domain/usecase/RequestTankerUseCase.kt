package com.example.waterwatch.domain.usecase

import com.example.waterwatch.core.common.Resource
import com.example.waterwatch.core.validation.FormValidator
import com.example.waterwatch.domain.model.TankerRequest
import com.example.waterwatch.domain.repository.WaterReportRepository
import javax.inject.Inject

class RequestTankerUseCase @Inject constructor(
    private val repository: WaterReportRepository
) {
    suspend fun execute(
        capacityLiters: Int,
        deliveryAddress: String,
        zone: String,
        scheduledDate: String,
        timeSlot: String,
        contactPhone: String
    ): Resource<TankerRequest> {
        val addressValid = FormValidator.validateAddress(deliveryAddress)
        if (!addressValid.isValid) return Resource.Error(addressValid.errorMessage!!)

        val phoneValid = FormValidator.validatePhone(contactPhone)
        if (!phoneValid.isValid) return Resource.Error(phoneValid.errorMessage!!)

        return repository.requestTanker(
            capacityLiters = capacityLiters,
            deliveryAddress = deliveryAddress.trim(),
            zone = zone,
            scheduledDate = scheduledDate,
            timeSlot = timeSlot,
            contactPhone = contactPhone.trim()
        )
    }
}
