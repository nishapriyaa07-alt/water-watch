package com.example.waterwatch.presentation.screens.reports

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.waterwatch.core.common.UiState
import com.example.waterwatch.domain.model.WaterReport
import com.example.waterwatch.presentation.components.EmptyStateView
import com.example.waterwatch.presentation.components.ErrorStateView
import com.example.waterwatch.presentation.components.LoadingStateView
import com.example.waterwatch.presentation.components.ReportDetailDialog
import com.example.waterwatch.presentation.components.TankerRequestCard
import com.example.waterwatch.presentation.components.WaterReportCard
import com.example.waterwatch.presentation.components.WaterWatchTopBar
import com.example.waterwatch.presentation.theme.WaterWatchDimens
import com.example.waterwatch.presentation.viewmodel.ReportViewModel

@Composable
fun ReportHistoryScreen(
    viewModel: ReportViewModel,
    onBackClick: () -> Unit
) {
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    var selectedReport by remember { mutableStateOf<WaterReport?>(null) }
    val userReportsState by viewModel.userReports.collectAsStateWithLifecycle()
    val tankerRequestsState by viewModel.userTankerRequests.collectAsStateWithLifecycle()

    selectedReport?.let { report ->
        ReportDetailDialog(
            report = report,
            onDismiss = { selectedReport = null }
        )
    }

    Scaffold(
        topBar = {
            WaterWatchTopBar(
                title = "My Reports & Requests",
                onBackClick = onBackClick
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            TabRow(selectedTabIndex = selectedTabIndex) {
                Tab(
                    selected = selectedTabIndex == 0,
                    onClick = { selectedTabIndex = 0 },
                    text = { Text("Outage Reports") }
                )
                Tab(
                    selected = selectedTabIndex == 1,
                    onClick = { selectedTabIndex = 1 },
                    text = { Text("Tanker Orders") }
                )
            }

            Spacer(modifier = Modifier.height(WaterWatchDimens.SpaceMedium))

            when (selectedTabIndex) {
                0 -> {
                    when (val state = userReportsState) {
                        is UiState.Loading -> LoadingStateView()
                        is UiState.Success -> {
                            val reports = state.data
                            if (reports.isEmpty()) {
                                EmptyStateView(
                                    title = "No Outage Reports Logged",
                                    description = "You haven't submitted any water outage or leak reports yet."
                                )
                            } else {
                                LazyColumn(modifier = Modifier.padding(horizontal = WaterWatchDimens.SpaceLarge)) {
                                    items(reports, key = { it.id }) { report ->
                                        WaterReportCard(
                                            report = report,
                                            onClick = { selectedReport = report },
                                            modifier = Modifier.padding(bottom = WaterWatchDimens.SpaceMedium)
                                        )
                                    }
                                }
                            }
                        }
                        is UiState.Error -> ErrorStateView(
                            message = state.message,
                            onRetry = viewModel::loadHistory
                        )
                        is UiState.Empty -> EmptyStateView(
                            title = "No Outage Reports Logged",
                            description = "You haven't submitted any water outage or leak reports yet."
                        )
                        is UiState.Idle -> Unit
                    }
                }
                1 -> {
                    when (val state = tankerRequestsState) {
                        is UiState.Loading -> LoadingStateView()
                        is UiState.Success -> {
                            val requests = state.data
                            if (requests.isEmpty()) {
                                EmptyStateView(
                                    title = "No Tanker Orders",
                                    description = "You haven't placed any emergency water tanker orders yet."
                                )
                            } else {
                                LazyColumn(modifier = Modifier.padding(horizontal = WaterWatchDimens.SpaceLarge)) {
                                    items(requests, key = { it.id }) { request ->
                                        TankerRequestCard(
                                            request = request,
                                            modifier = Modifier.padding(bottom = WaterWatchDimens.SpaceMedium)
                                        )
                                    }
                                }
                            }
                        }
                        is UiState.Error -> ErrorStateView(
                            message = state.message,
                            onRetry = viewModel::loadHistory
                        )
                        is UiState.Empty -> EmptyStateView(
                            title = "No Tanker Orders",
                            description = "You haven't placed any emergency water tanker orders yet."
                        )
                        is UiState.Idle -> Unit
                    }
                }
            }
        }
    }
}
