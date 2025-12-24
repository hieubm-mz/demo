package com.sample.home

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

fun NavGraphBuilder.homeScreen() {
    composable<Home> {
        HomeScreen()
    }
}

fun NavController.navigateToHome() {
    navigate(Home) {
        launchSingleTop = true
        popUpTo(graph.startDestinationId) { inclusive = true }
    }
}

@Serializable
object Home
