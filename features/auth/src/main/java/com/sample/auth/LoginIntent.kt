package com.sample.auth

internal sealed interface LoginIntent {
    data class UpdateEmail(val value: String) : LoginIntent
    data class UpdatePassword(val value: String) : LoginIntent
    data class UpdateRememberMe(val value: Boolean) : LoginIntent
    object Login : LoginIntent
    object InvalidateEmail : LoginIntent
    object StopLoading: LoginIntent
}
