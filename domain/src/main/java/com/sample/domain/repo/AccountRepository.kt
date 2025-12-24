package com.sample.domain.repo

interface AccountRepository {

    suspend fun login(email: String, password: String, hasRemember: Boolean)
}
