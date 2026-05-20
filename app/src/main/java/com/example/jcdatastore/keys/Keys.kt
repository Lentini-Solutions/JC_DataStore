package com.example.jcdatastore.keys

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey

object Keys {
    val FIRST_TIME = booleanPreferencesKey("k_fist_time")
    const val DS_APP = "data_store_app"

    val USERNAME = stringPreferencesKey("k_username")

    val COUNTRY = stringPreferencesKey("k_countries")
}