package com.sample.domain.repo

import com.sample.domain.model.MovieOverview

interface MovieRepository {

    suspend fun getNowPlayingMovies(): List<MovieOverview>
}
