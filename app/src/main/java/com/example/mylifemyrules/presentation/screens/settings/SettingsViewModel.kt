package com.example.mylifemyrules.presentation.screens.settings

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.mylifemyrules.data.SettingsDataStore
import com.example.mylifemyrules.domain.model.Settings
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(app: Application) : AndroidViewModel(app) {
    private val store = SettingsDataStore(app)

    val settings = store.settingsFlow.stateIn(viewModelScope, SharingStarted.Eagerly, Settings())

    fun toggleTheme(enabled: Boolean) {
        viewModelScope.launch { store.saveDarkTheme(enabled) }
    }

    fun toggleNotifications(enabled: Boolean) {
        viewModelScope.launch { store.saveNotifications(enabled) }
    }
}
