package com.sona.core.common.domain.repository

import com.sona.core.common.model.Artist
import com.sona.core.common.model.Comment
import com.sona.core.common.model.Playlist
import com.sona.core.common.model.SearchResult
import com.sona.core.common.model.Track

interface MusicRepository {

    suspend fun getTrending(
        genre: String? = null,
        time: String = "week",
        limit: Int = 50,
        offset: Int = 0,
    ): Result<List<Track>>

    suspend fun getUndergroundTrending(
        limit: Int = 50,
        offset: Int = 0,
    ): Result<List<Track>>

    suspend fun search(query: String, limit: Int = 25): Result<SearchResult>

    suspend fun searchSuggestions(query: String, limit: Int = 10): Result<List<String>>

    suspend fun getTrack(trackId: String): Result<Track>

    suspend fun getRelatedTracks(
        trackId: String,
        limit: Int = 25,
        offset: Int = 0,
    ): Result<List<Track>>

    suspend fun getTrackComments(
        trackId: String,
        limit: Int = 25,
        offset: Int = 0,
    ): Result<List<Comment>>

    suspend fun postTrackComment(
        trackId: String,
        message: String,
        parentId: String? = null,
    ): Result<Comment>

    suspend fun getUser(userId: String): Result<Artist>

    suspend fun getUserTracks(userId: String, limit: Int = 50, offset: Int = 0): Result<List<Track>>

    suspend fun getUserPlaylists(
        userId: String,
        limit: Int = 50,
        offset: Int = 0,
    ): Result<List<Playlist>>

    suspend fun getUserFavorites(
        userId: String,
        limit: Int = 50,
        offset: Int = 0,
    ): Result<List<Track>>

    suspend fun getPlaylist(playlistId: String): Result<Playlist>

    suspend fun getPlaylistTracks(playlistId: String): Result<List<Track>>

    suspend fun getTrendingPlaylists(
        time: String = "week",
        limit: Int = 25,
        offset: Int = 0,
    ): Result<List<Playlist>>

    suspend fun getCurrentUser(): Result<Artist>
}
