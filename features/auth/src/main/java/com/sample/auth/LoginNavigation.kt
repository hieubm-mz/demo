package com.sample.auth

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

fun NavGraphBuilder.loginScreen(redirect: () -> Unit) {
    composable<Login> {
        LoginScreen(redirect = redirect)
    }
}

@Serializable
object Login
