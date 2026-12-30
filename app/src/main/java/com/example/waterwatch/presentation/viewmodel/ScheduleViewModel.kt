package com.example.waterwatch.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.waterwatch.core.common.Resource
import com.example.waterwatch.domain.model.WaterSupplySchedule
import com.example.waterwatch.domain.repository.WaterSupplyRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ScheduleUiState(
    val selectedZone: String = "All Zones",
    val schedules: List<WaterSupplySchedule> = emptyList(),
    val isLoading: Boolean = true,
    val isRefreshing: Boolean = false,
    val errorMessage: String? = null
)

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class ScheduleViewModel @Inject constructor(
    private val waterSupplyRepository: WaterSupplyRepository
) : ViewModel() {

    private val selectedZoneFlow = MutableStateFlow("All Zones")

    private val _uiState = MutableStateFlow(ScheduleUiState())
    val uiState: StateFlow<ScheduleUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            selectedZoneFlow
                .flatMapLatest { zone -> waterSupplyRepository.getSchedules(zone) }
                .collect { resource ->
                    when (resource) {
                        is Resource.Loading -> {
                            _uiState.value = _uiState.value.copy(
                                isLoading = _uiState.value.schedules.isEmpty(),
                                errorMessage = null
                            )
                        }
                        is Resource.Success -> {
                            _uiState.value = _uiState.value.copy(
                                schedules = resource.data ?: emptyList(),
                                isLoading = false,
                                errorMessage = null
                            )
                        }
                        is Resource.Error -> {
                            _uiState.value = _uiState.value.copy(
                                isLoading = false,
                                errorMessage = resource.message
                            )
                        }
                    }
                }
        }
    }

    fun onZoneSelected(zone: String) {
        _uiState.value = _uiState.value.copy(selectedZone = zone)
        selectedZoneFlow.value = zone
    }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isRefreshing = true, errorMessage = null)
            val result = waterSupplyRepository.refreshSchedules()
            _uiState.value = _uiState.value.copy(
                isRefreshing = false,
                errorMessage = (result as? Resource.Error)?.message
            )
        }
    }

    fun retry() {
        val current = selectedZoneFlow.value
        selectedZoneFlow.value = ""
        selectedZoneFlow.value = current
    }
}
