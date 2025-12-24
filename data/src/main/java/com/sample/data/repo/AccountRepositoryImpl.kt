package com.sample.data.repo

import com.sample.data.local.source.AccountLocalDataSource
import com.sample.data.remote.source.AccountRemoteDataSource
import com.sample.domain.model.IncorrectUsernameOrPasswordException
import com.sample.domain.repo.AccountRepository
import javax.inject.Inject
import com.sample.data.remote.schema.IncorrectUsernameOrPasswordException as RemoteIncorrectUsernameOrPasswordException

class AccountRepositoryImpl @Inject constructor(
    private val localDataSource: AccountLocalDataSource,
    private val remoteDataSource: AccountRemoteDataSource,
) : AccountRepository {

    override suspend fun login(email: String, password: String, hasRemember: Boolean) {
        try {
            remoteDataSource.login(email, password)
        } catch (_: RemoteIncorrectUsernameOrPasswordException) {
            throw IncorrectUsernameOrPasswordException()
        }
        localDataSource.hasRemember = hasRemember
    }
}