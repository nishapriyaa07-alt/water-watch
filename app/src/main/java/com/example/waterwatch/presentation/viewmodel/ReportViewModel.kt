package com.example.waterwatch.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.waterwatch.core.common.Resource
import com.example.waterwatch.core.common.UiState
import com.example.waterwatch.domain.model.TankerRequest
import com.example.waterwatch.domain.model.WaterReport
import com.example.waterwatch.domain.repository.WaterReportRepository
import com.example.waterwatch.domain.usecase.RequestTankerUseCase
import com.example.waterwatch.domain.usecase.SubmitWaterReportUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ReportOutageFormState(
    val issueType: String = "Complete Water Outage",
    val description: String = "",
    val zone: String = "Zone 1 - Blue Bay Harbour",
    val address: String = "742 Evergreen Terrace, Suite 4B",
    val urgencyLevel: String = "Medium",
    val photoUrl: String? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isSubmitted: Boolean = false,
    val submittedReport: WaterReport? = null
)

data class TankerRequestFormState(
    val capacityLiters: Int = 5000,
    val deliveryAddress: String = "742 Evergreen Terrace, Suite 4B",
    val zone: String = "Zone 1 - Blue Bay Harbour",
    val scheduledDate: String = "Today",
    val timeSlot: String = "02:00 PM - 04:00 PM",
    val contactPhone: String = "+1 (555) 234-5678",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isSuccess: Boolean = false,
    val confirmedRequest: TankerRequest? = null
)

@HiltViewModel
class ReportViewModel @Inject constructor(
    private val submitReportUseCase: SubmitWaterReportUseCase,
    private val requestTankerUseCase: RequestTankerUseCase,
    private val reportRepository: WaterReportRepository
) : ViewModel() {

    private val _reportFormState = MutableStateFlow(ReportOutageFormState())
    val reportFormState: StateFlow<ReportOutageFormState> = _reportFormState.asStateFlow()

    private val _tankerFormState = MutableStateFlow(TankerRequestFormState())
    val tankerFormState: StateFlow<TankerRequestFormState> = _tankerFormState.asStateFlow()

    private val _userReports = MutableStateFlow<UiState<List<WaterReport>>>(UiState.Loading())
    val userReports: StateFlow<UiState<List<WaterReport>>> = _userReports.asStateFlow()

    private val _userTankerRequests = MutableStateFlow<UiState<List<TankerRequest>>>(UiState.Loading())
    val userTankerRequests: StateFlow<UiState<List<TankerRequest>>> = _userTankerRequests.asStateFlow()

    private var reportsJob: Job? = null
    private var tankersJob: Job? = null

    init {
        loadHistory()
    }

    fun loadHistory() {
        reportsJob?.cancel()
        reportsJob = viewModelScope.launch {
            reportRepository.getUserReports().collect { res ->
                when (res) {
                    is Resource.Success -> _userReports.value = UiState.Success(res.data ?: emptyList())
                    is Resource.Error -> _userReports.value = UiState.Error(res.message ?: "Error loading reports")
                    is Resource.Loading -> _userReports.value = UiState.Loading()
                }
            }
        }
        tankersJob?.cancel()
        tankersJob = viewModelScope.launch {
            reportRepository.getTankerRequests().collect { res ->
                when (res) {
                    is Resource.Success -> _userTankerRequests.value = UiState.Success(res.data ?: emptyList())
                    is Resource.Error -> _userTankerRequests.value = UiState.Error(res.message ?: "Error loading requests")
                    is Resource.Loading -> _userTankerRequests.value = UiState.Loading()
                }
            }
        }
    }

    fun onIssueTypeChanged(type: String) {
        _reportFormState.value = _reportFormState.value.copy(issueType = type)
    }

    fun onZoneChanged(zone: String) {
        _reportFormState.value = _reportFormState.value.copy(zone = zone)
    }

    fun onDescriptionChanged(desc: String) {
        _reportFormState.value = _reportFormState.value.copy(description = desc, errorMessage = null)
    }

    fun onAddressChanged(address: String) {
        _reportFormState.value = _reportFormState.value.copy(address = address, errorMessage = null)
    }

    fun onUrgencyChanged(urgency: String) {
        _reportFormState.value = _reportFormState.value.copy(urgencyLevel = urgency)
    }

    fun submitReport() {
        val state = _reportFormState.value
        viewModelScope.launch {
            _reportFormState.value = state.copy(isLoading = true, errorMessage = null)
            val result = submitReportUseCase.execute(
                state.issueType,
                state.description,
                state.zone,
                state.address,
                state.urgencyLevel,
                state.photoUrl
            )
            when (result) {
                is Resource.Success -> {
                    _reportFormState.value = _reportFormState.value.copy(
                        isLoading = false,
                        isSubmitted = true,
                        submittedReport = result.data
                    )
                }
                is Resource.Error -> {
                    _reportFormState.value = _reportFormState.value.copy(
                        isLoading = false,
                        errorMessage = result.message
                    )
                }
                is Resource.Loading -> Unit
            }
        }
    }

    fun resetReportForm() {
        _reportFormState.value = ReportOutageFormState()
    }

    fun onTankerCapacityChanged(capacity: Int) {
        _tankerFormState.value = _tankerFormState.value.copy(capacityLiters = capacity)
    }

    fun onTankerAddressChanged(address: String) {
        _tankerFormState.value = _tankerFormState.value.copy(deliveryAddress = address, errorMessage = null)
    }

    fun onTankerPhoneChanged(phone: String) {
        _tankerFormState.value = _tankerFormState.value.copy(contactPhone = phone, errorMessage = null)
    }

    fun submitTankerRequest() {
        val state = _tankerFormState.value
        viewModelScope.launch {
            _tankerFormState.value = state.copy(isLoading = true, errorMessage = null)
            val result = requestTankerUseCase.execute(
                state.capacityLiters,
                state.deliveryAddress,
                state.zone,
                state.scheduledDate,
                state.timeSlot,
                state.contactPhone
            )
            when (result) {
                is Resource.Success -> {
                    _tankerFormState.value = _tankerFormState.value.copy(
                        isLoading = false,
                        isSuccess = true,
                        confirmedRequest = result.data
                    )
                }
                is Resource.Error -> {
                    _tankerFormState.value = _tankerFormState.value.copy(
                        isLoading = false,
                        errorMessage = result.message
                    )
                }
                is Resource.Loading -> Unit
            }
        }
    }
}
