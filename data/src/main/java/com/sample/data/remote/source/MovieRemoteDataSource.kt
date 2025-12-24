package com.sample.data.remote.source

import com.sample.data.remote.schema.MovieOverviewRemoteModel
import javax.inject.Inject

class MovieRemoteDataSource @Inject constructor() {

    suspend fun getNowPLayingMovies(): List<MovieOverviewRemoteModel> {
        return emptyList()
    }
}
