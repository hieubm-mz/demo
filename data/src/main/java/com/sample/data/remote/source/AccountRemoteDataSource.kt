package com.sample.data.remote.source

import com.sample.data.remote.schema.IncorrectUsernameOrPasswordException
import kotlinx.coroutines.delay
import javax.inject.Inject

class AccountRemoteDataSource @Inject constructor() {

    suspend fun login(email: String, password: String) {
        delay(timeMillis = 4_000L)
        if (email != MOCK_EMAIL || password != MOCK_PASSWORD) {
            throw IncorrectUsernameOrPasswordException()
        }
    }

    companion object {
        private const val MOCK_EMAIL = "hieubm@mz.co.kr"
        private const val MOCK_PASSWORD = "123456"
    }
}
