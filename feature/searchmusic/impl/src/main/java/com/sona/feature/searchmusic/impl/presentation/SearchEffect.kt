package com.sona.feature.searchmusic.impl.presentation

sealed interface SearchEffect {
    data class Message(val text: String) : SearchEffect
}
