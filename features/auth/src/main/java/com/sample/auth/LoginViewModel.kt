package com.sample.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sample.domain.model.InvalidEmailException
import com.sample.domain.usecase.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState = _uiState.asStateFlow()

    private val _event = Channel<LoginEvent>(capacity = Channel.CONFLATED)
    internal val event = _event.receiveAsFlow()

    internal fun process(intent: LoginIntent) {
        val newState = reduce(_uiState.value, intent)

        _uiState.value = newState
        when (intent) {
            LoginIntent.Login -> login()
            else -> Unit
        }
    }

    private fun login() {
        viewModelScope.launch {
            try {
                with(uiState.value) {
                    loginUseCase(email, password, hasRemember)
                }
                _event.send(LoginEvent.Redirect)
            } catch (_: InvalidEmailException) {
                process(LoginIntent.InvalidateEmail)
            } catch (error: Exception) {
                _event.send(LoginEvent.ShowToast(error.message))
            } finally {
                process(LoginIntent.StopLoading)
            }
        }
    }
}
