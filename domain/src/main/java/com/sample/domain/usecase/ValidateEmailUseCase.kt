package com.sample.domain.usecase

import javax.inject.Inject

class ValidateEmailUseCase @Inject constructor() {
    private val regex = PATTERN_EMAIL.toRegex()

    operator fun invoke(email: String): Boolean {
        return email.trim().isNotEmpty() && email.matches(regex = regex)
    }

    companion object {
        /**
         * - Letters, numbers, dots, underscores, plus signs, and hyphens before the @
         *
         *
         * - Valid domain after @, followed by dot (.) and at least 2-letter domain extension.
         */
        const val PATTERN_EMAIL: String =
            "^(?=.*[a-zA-Z0-9])(?!.*\\.{2})(?!.*\\.\\.)[a-zA-Z0-9][a-zA-Z0-9._+-]*[a-zA-Z0-9]@[a-zA-Z0-9]+(?:\\.[a-zA-Z0-9-]+)*\\.[a-zA-Z]{2,}$"
    }
}