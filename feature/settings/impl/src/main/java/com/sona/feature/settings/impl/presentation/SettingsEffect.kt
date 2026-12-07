package com.sona.feature.settings.impl.presentation

sealed interface SettingsEffect {
    data class Message(val text: String) : SettingsEffect
    data class OpenBrowser(val url: String) : SettingsEffect
}
