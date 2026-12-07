package com.sona.feature.settings.impl.presentation

import com.sona.core.common.domain.model.AppSettings

data class SettingsUiState(
    val isLoading: Boolean = true,
    val settings: AppSettings = AppSettings(),
    val tokenDraft: String = "",
    val isSavingToken: Boolean = false,
    val isAuthLoading: Boolean = false,
    val showClearDialog: Boolean = false,
    val device: DeviceSummary? = null,
)
