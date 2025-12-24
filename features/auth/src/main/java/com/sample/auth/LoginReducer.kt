package com.sample.auth

internal fun reduce(state: LoginUiState, intent: LoginIntent): LoginUiState {
    return when (intent) {
        is LoginIntent.UpdateEmail -> state.copy(email = intent.value, isInvalid = false)
        is LoginIntent.UpdatePassword -> state.copy(password = intent.value)
        is LoginIntent.UpdateRememberMe -> state.copy(hasRemember = intent.value)
        LoginIntent.Login -> state.copy(isLoading = true)
        LoginIntent.InvalidateEmail -> state.copy(isInvalid = true)
        LoginIntent.StopLoading -> state.copy(isLoading = false)
    }
}
