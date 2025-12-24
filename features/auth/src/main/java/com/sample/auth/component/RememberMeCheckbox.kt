package com.sample.auth.component

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.sample.auth.R

@Composable
internal fun RememberMeCheckbox(
    checked: Boolean,
    onCheckedChanged: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChanged,
        )

        Text(
            text = stringResource(R.string.label_remember_me),
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@Preview
@Composable
private fun DefaultPreview() {
    MaterialTheme {
        RememberMeCheckbox(
            checked = true,
            onCheckedChanged = {}
        )
    }
}
