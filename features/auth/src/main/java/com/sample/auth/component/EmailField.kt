package com.sample.auth.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import com.sample.auth.R

@Composable
internal fun EmailField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    isError: Boolean = false,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        label = {
            Text(text = stringResource(R.string.label_email))
        },
        supportingText = EmailFieldDefaults.supportingText(isError),
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Email,
            imeAction = ImeAction.Next,
        ),
        isError = isError,
        maxLines = 1,
    )
}

private object EmailFieldDefaults {

    @Composable
    fun supportingText(isError: Boolean): (@Composable () -> Unit)? {
        return when {
            isError -> {
                @Composable {
                    Text(text = stringResource(R.string.msg_invalid_email))
                }
            }

            else -> null
        }
    }
}

@Preview
@Composable
private fun DefaultPreview() {
    MaterialTheme {
        EmailField(
            value = "",
            onValueChange = {}
        )
    }
}
