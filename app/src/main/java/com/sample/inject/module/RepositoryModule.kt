package com.sample.inject.module

import com.sample.data.repo.AccountRepositoryImpl
import com.sample.data.repo.MovieRepositoryImpl
import com.sample.domain.repo.AccountRepository
import com.sample.domain.repo.MovieRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindAccountRepository(impl: AccountRepositoryImpl): AccountRepository

    @Binds
    abstract fun bindMovieRepository(impl: MovieRepositoryImpl): MovieRepository
}