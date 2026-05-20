package com.example.jcdatastore.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.jcdatastore.R
import com.example.jcdatastore.ui.theme.Typography

@Preview(showBackground = true)
@Composable
fun MainPreview(){
    MainView(Modifier.padding(top = 24.dp),
        username = "",
        countryValue = "",
        onValueChange = { "" },
        countries = listOf("México", "Guatemala"),
        inProgress = false,
        onAddCountry = {}
    )
}

@Composable
fun MainView(
    modifier: Modifier,
    username: String,
    countries: List<String>,
    countryValue: String,
    onValueChange: (String) -> Unit,
    inProgress: Boolean,
    onAddCountry: (String) -> Unit
){

    val appName = stringResource(R.string.app_name)
    val welcomeTitle = stringResource(R.string.main_title, username)
    val title = if(username.isEmpty()) appName else welcomeTitle

    Column(
        modifier.padding(
            horizontal = dimensionResource(R.dimen.common_padding_extra_default),
            vertical = dimensionResource(R.dimen.common_padding_default)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = title, style = Typography.headlineMedium)
        OutlinedTextField(
            value = countryValue,
            onValueChange = onValueChange,
            modifier = Modifier
                .padding(top = dimensionResource(R.dimen.common_padding_default))
                .fillMaxWidth(),
            label = {
                Text(text = stringResource(R.string.hint_country))
            },
            enabled = !inProgress
        )
        Button(
            onClick = {
                onAddCountry(countryValue)
            },
            modifier = Modifier.fillMaxWidth()
                .padding(top = dimensionResource(R.dimen.common_padding_default))
        ) {
            Text(text = stringResource(R.string.save_country))
            Icon(painterResource(R.drawable.ic_add_country), contentDescription = null)
        }

        val progressAlpha = if(inProgress) 1f else 0f
        LinearProgressIndicator(
            modifier = Modifier.padding(
                dimensionResource(R.dimen.common_padding_default))
                .fillMaxWidth()
                .alpha(progressAlpha),
        )

        LazyColumn {
            items(countries.size){index ->
                Text(text = countries[index],
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = dimensionResource(R.dimen.common_padding_min)),
                    style = Typography.titleLarge
                )
            }
        }
    }
}