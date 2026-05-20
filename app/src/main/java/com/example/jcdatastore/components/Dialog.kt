package com.example.jcdatastore.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.integerResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.window.Dialog
import com.example.jcdatastore.R
@Composable
fun MyDialogInput(
    onDismissRequest: () -> Unit,
    onConfirmRequest: (String) -> Unit
){

    var textValue by remember { mutableStateOf("") }
    val maxLength = integerResource(R.integer.max_length_username)

    Dialog(onDismissRequest = { onDismissRequest() }) {
        Card() {
            Column(
                Modifier
                    .padding(
                        dimensionResource(R.dimen.common_padding_default)
                    )
            ) {
                Text(text = stringResource(R.string.dialog_title))
                OutlinedTextField(
                    value = textValue,
                    onValueChange = {
                        if(it.length <= maxLength){
                            textValue = it
                        }
                    },
                    label = {
                        Text(text=stringResource(R.string.hint_username))
                    },
                    modifier = Modifier
                        .padding(
                            vertical = dimensionResource(R.dimen.common_padding_default)
                        ),
                    supportingText = {
                        Row {
                            Text(text=stringResource(R.string.required_helper))
                            Spacer(Modifier.weight(1f))
                            Text(text="${textValue.length}/$maxLength")
                        }
                    }
                )
                Row {
                    Spacer(Modifier.weight(1f))
                    Button(onClick = { onConfirmRequest(textValue) }) {
                        Text(text = stringResource(R.string.btn_register))
                    }
                }
            }
        }
    }
}
