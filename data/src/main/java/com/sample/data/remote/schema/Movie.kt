package com.sample.data.remote.schema

data class MovieOverviewRemoteModel(
    val id: Int,
    val title: String,
    val posterPath: String?,
    val voteAverage: Float,
) {
    val posterUrl: String?
        get() = posterPath?.let { path -> "https://image.tmdb.org/t/p/w500/$path" }
}
