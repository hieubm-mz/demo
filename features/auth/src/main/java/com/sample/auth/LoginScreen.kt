package com.sample.auth

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.flowWithLifecycle
import com.sample.auth.component.EmailField
import com.sample.auth.component.LoginButton
import com.sample.auth.component.PasswordField
import com.sample.auth.component.RememberMeCheckbox
import com.sample.auth.dialog.LoadingDialog

@Composable
fun LoginScreen(
    redirect: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: LoginViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val lifecycleOwner = LocalLifecycleOwner.current
    val focusManager = LocalFocusManager.current
    val context = LocalContext.current

    LoginScreen(
        uiState = uiState,
        modifier = modifier,
        onClearFocusRequest = focusManager::clearFocus,
        onEmailChanged = { email ->
            viewModel.process(LoginIntent.UpdateEmail(email))
        },
        onPasswordChanged = { password ->
            viewModel.process(LoginIntent.UpdatePassword(password))
        },
        onRememberMeChanged = { hasRemember ->
            viewModel.process(LoginIntent.UpdateRememberMe(hasRemember))
        },
        onLogin = {
            focusManager.clearFocus()
            viewModel.process(LoginIntent.Login)
        }
    )

    LaunchedEffect(lifecycleOwner) {
        viewModel.event
            .flowWithLifecycle(lifecycleOwner.lifecycle)
            .collect { event ->
                when (event) {
                    is LoginEvent.Redirect -> redirect()
                    is LoginEvent.ShowToast ->
                        Toast.makeText(context, event.message, Toast.LENGTH_SHORT).show()
                }
            }
    }
}

@Composable
fun LoginScreen(
    uiState: LoginUiState,
    modifier: Modifier = Modifier,
    onClearFocusRequest: () -> Unit = {},
    onEmailChanged: (String) -> Unit = {},
    onPasswordChanged: (String) -> Unit = {},
    onRememberMeChanged: (Boolean) -> Unit = {},
    onLogin: () -> Unit = {},
) {
    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .clickable(
                indication = null,
                interactionSource = null,
                onClick = onClearFocusRequest,
            )
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(
                space = 16.dp,
                alignment = Alignment.CenterVertically
            ),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = stringResource(R.string.headline_login),
                style = MaterialTheme.typography.displayMedium
            )

            EmailField(
                value = uiState.email,
                onValueChange = onEmailChanged,
                modifier = Modifier.padding(horizontal = 24.dp),
                isError = uiState.isInvalid,
            )

            PasswordField(
                value = uiState.password,
                onValueChange = onPasswordChanged,
                modifier = Modifier.padding(horizontal = 24.dp),
            )

            RememberMeCheckbox(
                checked = uiState.hasRemember,
                onCheckedChanged = onRememberMeChanged,
            )

            LoginButton(
                onClick = onLogin,
                modifier = Modifier.padding(horizontal = 24.dp),
                enabled = uiState.email.isNotBlank() && uiState.password.isNotBlank()
            )
        }
    }

    if (uiState.isLoading) {
        LoadingDialog()
    }
}

@Preview
@Composable
private fun DefaultPreview() {
    MaterialTheme {
        LoginScreen(uiState = LoginUiState())
    }
}
