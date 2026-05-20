package com.example.jcdatastore

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.lifecycleScope
import com.example.jcdatastore.components.MyDialogInput
import com.example.jcdatastore.datastore.DataStoreSource
import com.example.jcdatastore.screens.MainPreview
import com.example.jcdatastore.screens.MainView
import com.example.jcdatastore.ui.theme.JCDataStoreTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private val dataStoreSource: DataStoreSource by lazy { DataStoreSource(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JCDataStoreTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    var openDialog by remember { mutableStateOf(false) }
                    var usernameValue by remember { mutableStateOf("") }
                    var countries by remember { mutableStateOf(listOf<String>()) }
                    var inProgress by remember { mutableStateOf(true) }
                    var countryValue by remember { mutableStateOf("") }

                    MainView(
                        modifier = Modifier.padding(innerPadding),
                        username = usernameValue,
                        countryValue = countryValue,
                        onValueChange = { countryValue = it },
                        countries = countries,
                        inProgress = inProgress,
                        onAddCountry = { country ->
                            addCountry(country, onFinished = { isSuccess ->
                                if(isSuccess){
                                    inProgress = true
                                    refreshAdapter { list ->
                                        countries = list
                                        inProgress = false
                                    }
                                    countryValue = ""
                                }else{
                                    inProgress = false
                                }
                            })
                        }
                    )

                    if(openDialog) {
                        MyDialogInput(
                            onConfirmRequest = { username ->
                                if(username.isBlank()){
                                    Toast.makeText(
                                        this,
                                        R.string.register_invalid,
                                        Toast.LENGTH_SHORT).show()
                                }else{
                                    lifecycleScope.launch {
                                        dataStoreSource.saveUsername(username)
                                        Toast.makeText(this@MainActivity,
                                            R.string.register_success,
                                            Toast.LENGTH_SHORT).show()
                                    }
                                    usernameValue = username
                                    openDialog = false
                                }

                            },
                            onDismissRequest = {
                                openDialog = false
                            }
                        )
                    }

                    //LifeCycle - evaluate in even lifecycle, is saved dataStore, to show or not
                    val lifeCycleObserver = LifecycleEventObserver { _, event ->
                        when(event) {
                            Lifecycle.Event.ON_START -> {
                                lifecycleScope.launch {
                                    val isFirstTime = dataStoreSource.getFirstTime()
                                    if(isFirstTime){
                                        inProgress = false
                                        openDialog = true
                                    }else{
                                        val username = dataStoreSource.getUsername()
                                        usernameValue = username
                                        refreshAdapter {list ->
                                            inProgress = true
                                            countries = list
                                            inProgress = false
                                        }
                                    }
                                }
                            }
                            else -> {}
                        }
                    }

                    //adiciona y remueve el observador de ciclo de vida
                    val lifecycle = LocalLifecycleOwner.current.lifecycle
                    DisposableEffect(lifecycle) {
                        lifecycle.addObserver(lifeCycleObserver)
                        onDispose {
                            lifecycle.removeObserver(lifeCycleObserver)
                        }
                    }
                }
            }
        }
    }

    private fun addCountry(country: String, onFinished: (Boolean) -> Unit){
        lifecycleScope.launch {
            try {
                dataStoreSource.addCountry(country)
                onFinished(true)
            }catch (e: Exception){
                onFinished(false)
                Toast.makeText(
                    this@MainActivity,
                    getString(R.string.error_when_added_country, country, e.message),
                    Toast.LENGTH_SHORT)
                    .show()
            }
        }
    }

    private fun refreshAdapter(onResult: (List<String>) -> Unit){
        lifecycleScope.launch {
            val countries = dataStoreSource.getCountries()
            delay(2_000)
            onResult(countries)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    JCDataStoreTheme {
        MainPreview()
    }
}