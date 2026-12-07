package com.sona.core.network.audius.dto

import com.google.gson.annotations.SerializedName

data class TrackDto(
    @SerializedName("id") val id: String? = null,
    @SerializedName("title") val title: String? = null,
    @SerializedName("user") val user: UserDto? = null,
    @SerializedName("artwork") val artwork: ArtworkDto? = null,
    @SerializedName("genre") val genre: String? = null,
    @SerializedName("mood") val mood: String? = null,
    @SerializedName("duration") val duration: Int? = null,
    @SerializedName("play_count") val playCount: Long? = null,
    @SerializedName("favorite_count") val favoriteCount: Long? = null,
    @SerializedName("repost_count") val repostCount: Long? = null,
    @SerializedName("comment_count") val commentCount: Long? = null,
    @SerializedName("description") val description: String? = null,
    @SerializedName("is_streamable") val isStreamable: Boolean? = null,
    @SerializedName("is_downloadable") val isDownloadable: Boolean? = null,
    @SerializedName("is_unlisted") val isUnlisted: Boolean? = null,
    @SerializedName("has_current_user_favorited") val isFavorite: Boolean? = null,
    @SerializedName("has_current_user_reposted") val isReposted: Boolean? = null,
    @SerializedName("release_date") val releaseDate: String? = null,
    @SerializedName("permalink") val permalink: String? = null,
    @SerializedName("tags") val tags: String? = null,
)
