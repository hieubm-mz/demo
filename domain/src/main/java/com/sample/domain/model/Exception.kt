package com.sample.domain.model

class InvalidEmailException: IllegalArgumentException("Invalid email address.")
class IncorrectUsernameOrPasswordException: RuntimeException("Incorrect username or password.")
