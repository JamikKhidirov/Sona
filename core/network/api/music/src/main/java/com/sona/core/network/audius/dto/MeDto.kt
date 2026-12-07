package com.sona.core.network.audius.dto

import com.google.gson.annotations.SerializedName

data class MeDto(
    @SerializedName("userId") val userId: String? = null,
    @SerializedName("id") val id: String? = null,
    @SerializedName("name") val name: String? = null,
    @SerializedName("handle") val handle: String? = null,
    @SerializedName("verified") val verified: Boolean? = null,
    @SerializedName("profilePicture") val profilePicture: ArtworkDto? = null,
    @SerializedName("profile_picture") val profilePictureSnake: ArtworkDto? = null,
)
