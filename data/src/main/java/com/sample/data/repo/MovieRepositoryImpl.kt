package com.sample.data.repo

import com.sample.data.model.asExternalModel
import com.sample.data.remote.schema.MovieOverviewRemoteModel
import com.sample.data.remote.source.MovieRemoteDataSource
import com.sample.domain.model.MovieOverview
import com.sample.domain.repo.MovieRepository
import javax.inject.Inject

class MovieRepositoryImpl @Inject constructor(
    private val remoteDataSource: MovieRemoteDataSource,
) : MovieRepository {

    override suspend fun getNowPlayingMovies(): List<MovieOverview> {
        return remoteDataSource
            .getNowPLayingMovies()
            .map(MovieOverviewRemoteModel::asExternalModel)
    }
}
