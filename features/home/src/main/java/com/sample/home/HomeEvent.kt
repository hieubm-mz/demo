package com.sample.home

sealed interface HomeEvent {
    data class ShowToast(val message: String?): HomeEvent
}
