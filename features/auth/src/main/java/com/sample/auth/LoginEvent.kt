package com.sample.auth

internal sealed interface LoginEvent {
    object Redirect : LoginEvent
    data class ShowToast(val message: String?) : LoginEvent
}
