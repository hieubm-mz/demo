package com.sample.data.remote.source

import com.sample.data.remote.schema.MovieOverviewRemoteModel
import kotlinx.coroutines.delay
import javax.inject.Inject

class MovieRemoteDataSource @Inject constructor() {

    suspend fun getNowPLayingMovies(): List<MovieOverviewRemoteModel> {
        delay(timeMillis = 2_000L)
        return List(size = 16) { index ->
            MovieOverviewRemoteModel(
                id = index + 1000,
                title = "Movie $index",
                posterPath = null,
                voteAverage = 7.0f
            )
        }
    }
}
