package com.example.mylifemyrules.data

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import com.example.mylifemyrules.domain.model.Settings
import kotlinx.coroutines.flow.map

val Context.settingsDataStore by preferencesDataStore(name = "user_settings")

class SettingsDataStore(private val context: Context) {
    companion object {
        val DARK_THEME = booleanPreferencesKey("dark_theme")
        val NOTIFICATIONS = booleanPreferencesKey("notifications")
    }

    val settingsFlow = context.settingsDataStore.data.map { prefs ->
        Settings(
            isDarkTheme = prefs[DARK_THEME] ?: false,
            notificationsEnabled = prefs[NOTIFICATIONS] ?: true
        )
    }

    suspend fun saveDarkTheme(enabled: Boolean) {
        context.settingsDataStore.edit { it[DARK_THEME] = enabled }
    }

    suspend fun saveNotifications(enabled: Boolean) {
        context.settingsDataStore.edit { it[NOTIFICATIONS] = enabled }
    }
}
