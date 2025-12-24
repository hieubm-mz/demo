package com.sample.data.remote.schema

import java.lang.RuntimeException

open class MockException : RuntimeException()
class IncorrectUsernameOrPasswordException : MockException()
