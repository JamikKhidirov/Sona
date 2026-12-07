package com.sona.core.network.audius.dto

import com.google.gson.annotations.SerializedName

data class UpdatePlaylistRequest(
    @SerializedName("playlist_name") val playlistName: String? = null,
    @SerializedName("description") val description: String? = null,
    @SerializedName("is_private") val isPrivate: Boolean? = null,
    @SerializedName("is_album") val isAlbum: Boolean? = null,
)
