package com.sona.feature.searchmusic.impl.presentation

import com.sona.core.common.model.Track

sealed interface SearchIntent {
    data class QueryChanged(val query: String) : SearchIntent
    data class TabSelected(val tab: SearchTab) : SearchIntent
    data class PlayTrack(val track: Track) : SearchIntent
    data class ToggleFavorite(val track: Track) : SearchIntent
    data class BrowseGenre(val genre: String) : SearchIntent
    data class SelectSuggestion(val suggestion: String) : SearchIntent
    data object Retry : SearchIntent
    data object ClearQuery : SearchIntent
}
