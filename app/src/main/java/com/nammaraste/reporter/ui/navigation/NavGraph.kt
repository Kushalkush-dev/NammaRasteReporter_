package com.nammaraste.reporter.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.nammaraste.reporter.ui.auth.LoginScreen
import com.nammaraste.reporter.ui.camera.CameraScreen
import com.nammaraste.reporter.ui.home.HomeScreen
import com.nammaraste.reporter.ui.profile.ProfileScreen
import com.nammaraste.reporter.ui.reports.MyReportsScreen
import com.nammaraste.reporter.ui.reports.StatusTrackerScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    startDestination: String,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier) {
        NavHost(
            navController = navController,
            startDestination = startDestination
        ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Home.route) {
            HomeScreen(
                onCaptureClick = {
                    navController.navigate(Screen.Camera.route)
                },
                onTrackStatusClick = {
                    navController.navigate(Screen.StatusTracker.route)
                }
            )
        }

        composable(Screen.Camera.route) {
            CameraScreen(
                onReportCreated = {
                    navController.popBackStack()
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.MyReports.route) {
            MyReportsScreen()
        }

        composable(Screen.Profile.route) {
            ProfileScreen(
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.StatusTracker.route) {
            StatusTrackerScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
        }
    }
}