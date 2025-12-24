package com.sample.domain.model

data class MovieOverview(
    val id: Int,
    val title: String,
    val posterUrl: String?,
    val rating: Float
)
