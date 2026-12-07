package com.sona.feature.searchmusic.impl.presentation

import com.sona.core.common.model.Artist
import com.sona.core.common.model.Playlist
import com.sona.core.common.model.Track

data class SearchUiState(
    val query: String = "",
    val selectedTab: SearchTab = SearchTab.TRACKS,
    val isLoading: Boolean = false,
    val tracks: List<Track> = emptyList(),
    val artists: List<Artist> = emptyList(),
    val playlists: List<Playlist> = emptyList(),
    val suggestions: List<String> = emptyList(),
    val favoriteIds: Set<String> = emptySet(),
    val currentTrackId: String? = null,
    val isPlaying: Boolean = false,
    val error: String? = null,
) {
    val hasQuery: Boolean get() = query.isNotBlank()
    val hasResults: Boolean get() = tracks.isNotEmpty() || artists.isNotEmpty() || playlists.isNotEmpty()
}
