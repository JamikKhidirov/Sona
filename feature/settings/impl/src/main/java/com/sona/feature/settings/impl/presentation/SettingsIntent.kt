package com.sona.feature.settings.impl.presentation

import com.sona.core.common.model.ThemeMode

sealed interface SettingsIntent {
    data class ThemeChanged(val mode: ThemeMode) : SettingsIntent
    data class TokenChanged(val value: String) : SettingsIntent
    data object SaveToken : SettingsIntent
    data object ClearToken : SettingsIntent
    data object SignInWithAudius : SettingsIntent
    data object SignOut : SettingsIntent
    data class ClearDialogChanged(val visible: Boolean) : SettingsIntent
    data object ClearLibrary : SettingsIntent
    data object RefreshDevice : SettingsIntent
}
