package com.sona.core.network.audius.dto

import com.google.gson.annotations.SerializedName

data class PlaylistDto(
    @SerializedName("id") val id: String? = null,
    @SerializedName("playlist_id") val playlistId: String? = null,
    @SerializedName("playlist_name") val playlistName: String? = null,
    @SerializedName("description") val description: String? = null,
    @SerializedName("artwork") val artwork: ArtworkDto? = null,
    @SerializedName("user") val user: UserDto? = null,
    @SerializedName("track_count") val trackCount: Int? = null,
    @SerializedName("total_play_count") val playCount: Long? = null,
    @SerializedName("favorite_count") val favoriteCount: Long? = null,
    @SerializedName("repost_count") val repostCount: Long? = null,
    @SerializedName("is_album") val isAlbum: Boolean? = null,
    @SerializedName("is_private") val isPrivate: Boolean? = null,
    @SerializedName("permalink") val permalink: String? = null,
    @SerializedName("tracks") val tracks: List<TrackDto>? = null,
)
