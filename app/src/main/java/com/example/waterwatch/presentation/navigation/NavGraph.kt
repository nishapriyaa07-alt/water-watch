package com.example.waterwatch.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.waterwatch.presentation.screens.auth.ForgotPasswordScreen
import com.example.waterwatch.presentation.screens.auth.LoginScreen
import com.example.waterwatch.presentation.screens.auth.RegisterScreen
import com.example.waterwatch.presentation.screens.dashboard.HomeScreen
import com.example.waterwatch.presentation.screens.notifications.NotificationsScreen
import com.example.waterwatch.presentation.screens.profile.EditProfileScreen
import com.example.waterwatch.presentation.screens.profile.ProfileScreen
import com.example.waterwatch.presentation.screens.reports.ReportHistoryScreen
import com.example.waterwatch.presentation.screens.reports.ReportOutageScreen
import com.example.waterwatch.presentation.screens.reports.RequestTankerScreen
import com.example.waterwatch.presentation.screens.schedule.ScheduleScreen
import com.example.waterwatch.presentation.screens.splash.SplashScreen
import com.example.waterwatch.presentation.viewmodel.AuthViewModel
import com.example.waterwatch.presentation.viewmodel.HomeViewModel
import com.example.waterwatch.presentation.viewmodel.MainViewModel
import com.example.waterwatch.presentation.viewmodel.NotificationsViewModel
import com.example.waterwatch.presentation.viewmodel.ProfileViewModel
import com.example.waterwatch.presentation.viewmodel.ReportViewModel
import com.example.waterwatch.presentation.viewmodel.ScheduleViewModel

@Composable
fun WaterWatchNavGraph(
    navController: NavHostController,
    mainViewModel: MainViewModel
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val isLoggedIn by mainViewModel.isUserLoggedIn.collectAsStateWithLifecycle()

    val onBottomNavItemSelected: (String) -> Unit = { route ->
        if (route != currentRoute) {
            navController.navigate(route) {
                popUpTo(Screen.Home.route) { saveState = true }
                launchSingleTop = true
                restoreState = true
            }
        }
    }

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onNavigateNext = {
                    val destination = if (isLoggedIn == true) {
                        Screen.Home.route
                    } else {
                        Screen.Login.route
                    }
                    navController.navigate(destination) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Login.route) {
            val viewModel: AuthViewModel = hiltViewModel()
            LoginScreen(
                viewModel = viewModel,
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                },
                onNavigateToForgotPassword = {
                    navController.navigate(Screen.ForgotPassword.route)
                }
            )
        }

        composable(Screen.Register.route) {
            val viewModel: AuthViewModel = hiltViewModel()
            RegisterScreen(
                viewModel = viewModel,
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Register.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Register.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.ForgotPassword.route) {
            val viewModel: AuthViewModel = hiltViewModel()
            ForgotPasswordScreen(
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.Home.route) {
            val viewModel: HomeViewModel = hiltViewModel()
            HomeScreen(
                viewModel = viewModel,
                currentRoute = currentRoute,
                onNavigateToSchedule = { navController.navigate(Screen.Schedule.route) },
                onNavigateToReportOutage = { navController.navigate(Screen.ReportOutage.route) },
                onNavigateToRequestTanker = { navController.navigate(Screen.RequestTanker.route) },
                onNavigateToReportHistory = { navController.navigate(Screen.ReportHistory.route) },
                onNavigateToNotifications = { navController.navigate(Screen.Notifications.route) },
                onNavigateToProfile = { onBottomNavItemSelected(Screen.Profile.route) },
                onBottomNavItemSelected = onBottomNavItemSelected
            )
        }

        composable(Screen.Schedule.route) {
            val viewModel: ScheduleViewModel = hiltViewModel()
            ScheduleScreen(
                viewModel = viewModel,
                currentRoute = currentRoute,
                onBottomNavItemSelected = onBottomNavItemSelected
            )
        }

        composable(Screen.ReportOutage.route) {
            val viewModel: ReportViewModel = hiltViewModel()
            ReportOutageScreen(
                viewModel = viewModel,
                currentRoute = currentRoute,
                onNavigateToHistory = { navController.navigate(Screen.ReportHistory.route) },
                onBottomNavItemSelected = onBottomNavItemSelected
            )
        }

        composable(Screen.RequestTanker.route) {
            val viewModel: ReportViewModel = hiltViewModel()
            RequestTankerScreen(
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() },
                onNavigateToHistory = {
                    navController.navigate(Screen.ReportHistory.route) {
                        popUpTo(Screen.Home.route)
                    }
                }
            )
        }

        composable(Screen.ReportHistory.route) {
            val viewModel: ReportViewModel = hiltViewModel()
            ReportHistoryScreen(
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.Notifications.route) {
            val viewModel: NotificationsViewModel = hiltViewModel()
            NotificationsScreen(
                viewModel = viewModel,
                currentRoute = currentRoute,
                onBottomNavItemSelected = onBottomNavItemSelected
            )
        }

        composable(Screen.Profile.route) {
            val viewModel: ProfileViewModel = hiltViewModel()
            ProfileScreen(
                viewModel = viewModel,
                currentRoute = currentRoute,
                onNavigateToEditProfile = { navController.navigate(Screen.EditProfile.route) },
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                },
                onBottomNavItemSelected = onBottomNavItemSelected
            )
        }

        composable(Screen.EditProfile.route) {
            val viewModel: ProfileViewModel = hiltViewModel()
            EditProfileScreen(
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
