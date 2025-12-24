package com.sample.domain.usecase

import com.sample.domain.model.InvalidEmailException
import com.sample.domain.repo.AccountRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val validateEmailUseCase: ValidateEmailUseCase,
    private val accountRepo: AccountRepository
) {

    suspend operator fun invoke(email: String, password: String, hasRemember: Boolean) {
        if (!validateEmailUseCase(email)) {
            throw InvalidEmailException()
        }

        accountRepo.login(email, password, hasRemember)
    }
}