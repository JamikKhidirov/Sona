package com.sona.core.network.audius.mapper

import com.sona.core.common.model.Artist
import com.sona.core.network.audius.dto.UserDto

fun UserDto.toDomain(): Artist = Artist(
    id = id.orEmpty(),
    handle = handle.orEmpty(),
    name = name.orEmpty(),
    avatarUrl = profilePicture.toDomain()?.bestUrl(),
    coverUrl = coverPhoto.toDomain()?.bestUrl(),
    bio = bio,
    followerCount = followerCount ?: 0L,
    trackCount = trackCount ?: 0L,
    isVerified = isVerified == true,
)
