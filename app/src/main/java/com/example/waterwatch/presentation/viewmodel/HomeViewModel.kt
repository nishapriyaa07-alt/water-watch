package com.example.waterwatch.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.waterwatch.core.common.Resource
import com.example.waterwatch.domain.model.NotificationItem
import com.example.waterwatch.domain.model.User
import com.example.waterwatch.domain.model.WaterSupplySchedule
import com.example.waterwatch.domain.model.WaterUsage
import com.example.waterwatch.domain.repository.NotificationRepository
import com.example.waterwatch.domain.repository.UserRepository
import com.example.waterwatch.domain.repository.WaterSupplyRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val user: User? = null,
    val activeSchedule: WaterSupplySchedule? = null,
    val upcomingSchedules: List<WaterSupplySchedule> = emptyList(),
    val waterUsage: WaterUsage? = null,
    val unreadNotificationsCount: Int = 0,
    val recentNotifications: List<NotificationItem> = emptyList(),
    val isLoading: Boolean = true,
    val isRefreshing: Boolean = false,
    val errorMessage: String? = null
)

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val waterSupplyRepository: WaterSupplyRepository,
    private val notificationRepository: NotificationRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private var dashboardJob: Job? = null

    init {
        loadDashboardData()
    }

    fun loadDashboardData() {
        dashboardJob?.cancel()
        dashboardJob = viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            userRepository.getUserProfile()
                .flatMapLatest { userRes ->
                    val user = userRes.data
                    val zone = user?.zone.orEmpty()
                    combine(
                        waterSupplyRepository.getActiveSupply(zone),
                        waterSupplyRepository.getUpcomingSchedules(zone),
                        waterSupplyRepository.getWaterUsageSummary(),
                        notificationRepository.getNotifications()
                    ) { activeRes, upcomingRes, usageRes, notifRes ->
                        val isLoading = userRes is Resource.Loading ||
                            activeRes is Resource.Loading ||
                            upcomingRes is Resource.Loading ||
                            usageRes is Resource.Loading ||
                            notifRes is Resource.Loading

                        val error = listOf(userRes, activeRes, upcomingRes, usageRes, notifRes)
                            .firstNotNullOfOrNull { (it as? Resource.Error)?.message }

                        val notifications = notifRes.data ?: emptyList()

                        HomeUiState(
                            user = user,
                            activeSchedule = activeRes.data,
                            upcomingSchedules = upcomingRes.data ?: emptyList(),
                            waterUsage = usageRes.data,
                            unreadNotificationsCount = notifications.count { !it.isRead },
                            recentNotifications = notifications.take(2),
                            isLoading = isLoading,
                            isRefreshing = _uiState.value.isRefreshing,
                            errorMessage = error
                        )
                    }
                }.collect { newState ->
                    _uiState.value = newState
                }
        }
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
}
