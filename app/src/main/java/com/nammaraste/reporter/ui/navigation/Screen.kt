package com.nammaraste.reporter.ui.navigation

sealed class Screen(val route: String) {
    data object Login : Screen("login")
    data object Home : Screen("home")
    data object Camera : Screen("camera")
    data object MyReports : Screen("my_reports")
    data object Profile : Screen("profile")
    data object StatusTracker : Screen("status_tracker")
}

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: String
) {
    data object Report : BottomNavItem(Screen.Home.route, "Report", "add_circle")
    data object MyReports : BottomNavItem(Screen.MyReports.route, "My Reports", "list")
    data object Profile : BottomNavItem(Screen.Profile.route, "Profile", "person")
}