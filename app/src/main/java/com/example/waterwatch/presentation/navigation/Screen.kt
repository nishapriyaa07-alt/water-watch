package com.example.waterwatch.presentation.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash_screen")
    object Login : Screen("login_screen")
    object Register : Screen("register_screen")
    object ForgotPassword : Screen("forgot_password_screen")

    object Home : Screen("home_screen")
    object Schedule : Screen("schedule_screen")
    object ReportOutage : Screen("report_outage_screen")
    object RequestTanker : Screen("request_tanker_screen")
    object ReportHistory : Screen("report_history_screen")
    object Notifications : Screen("notifications_screen")
    object Profile : Screen("profile_screen")
    object EditProfile : Screen("edit_profile_screen")
}
