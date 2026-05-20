package com.example.jcdatastore.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import com.example.jcdatastore.keys.Keys
import kotlinx.coroutines.flow.first

class DataStoreSource(private val context: Context) {

    private val Context.dataStore: DataStore<Preferences>
        by preferencesDataStore(Keys.DS_APP)

    suspend fun getFirstTime(): Boolean {
        val firstTime = getPreferences()[Keys.FIRST_TIME]
        return firstTime ?: true
    }

    suspend fun saveFirstTime() {
        context.dataStore.edit {preferences ->
            preferences[Keys.FIRST_TIME] = false
        }
    }

    private suspend fun getPreferences() = context.dataStore.data.first()

    suspend fun getUsername(): String{
        return getPreferences()[Keys.USERNAME] ?: ""
    }

    suspend fun saveUsername(username: String) {
        context.dataStore.edit { preferences ->
            preferences[Keys.FIRST_TIME] = false
            preferences[Keys.USERNAME] = username
        }
    }

    suspend fun addCountry(country: String){
        context.dataStore.edit { preferences ->
            val currentCountries = getCountriesRaw()
            val newCountries = if (currentCountries.isEmpty()) country
                                else "$currentCountries,$country"
            preferences[Keys.COUNTRY] = newCountries
        }
    }

    suspend fun getCountries(): List<String> {
        val rawCountries = getCountriesRaw()
        val countries = rawCountries.split(",")
        return countries
    }

    suspend fun getCountriesRaw(): String {
        return getPreferences()[Keys.COUNTRY] ?: ""
    }
}
