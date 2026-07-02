package com.example.movies.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_prefs")

class PreferencesManager(private val context: Context) {

    companion object {
        val SORT_KEY = stringPreferencesKey("sort_order")
    }

    val sortOrderFlow: Flow<String> = context.dataStore.data.map { prefs ->
        prefs[SORT_KEY] ?: "name"
    }

    suspend fun saveSortOrder(order: String) {
        context.dataStore.edit { prefs ->
            prefs[SORT_KEY] = order
        }
    }
}
