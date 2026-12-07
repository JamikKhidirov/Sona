package com.sona.core.network.audius.dto

import com.google.gson.annotations.SerializedName

data class UserDto(
    @SerializedName("id") val id: String? = null,
    @SerializedName("handle") val handle: String? = null,
    @SerializedName("name") val name: String? = null,
    @SerializedName("profile_picture") val profilePicture: ArtworkDto? = null,
    @SerializedName("cover_photo") val coverPhoto: ArtworkDto? = null,
    @SerializedName("bio") val bio: String? = null,
    @SerializedName("follower_count") val followerCount: Long? = null,
    @SerializedName("followee_count") val followeeCount: Long? = null,
    @SerializedName("track_count") val trackCount: Long? = null,
    @SerializedName("playlist_count") val playlistCount: Long? = null,
    @SerializedName("album_count") val albumCount: Long? = null,
    @SerializedName("is_verified") val isVerified: Boolean? = null,
    @SerializedName("is_following") val isFollowing: Boolean? = null,
    @SerializedName("is_muted") val isMuted: Boolean? = null,
    @SerializedName("location") val location: String? = null,
)
