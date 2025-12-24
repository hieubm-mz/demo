package com.sample.auth

import androidx.compose.runtime.Immutable

@Immutable
data class LoginUiState(
    val email: String = "",
    val isInvalid: Boolean = false,
    val password: String = "",
    val hasRemember: Boolean = false,
    val isLoading: Boolean = false,
)
