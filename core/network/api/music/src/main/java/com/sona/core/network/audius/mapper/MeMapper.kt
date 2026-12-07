package com.sona.core.network.audius.mapper

import com.sona.core.common.model.Artist
import com.sona.core.network.audius.dto.MeDto

fun MeDto.toDomain(): Artist = Artist(
    id = userId?.toString() ?: id.orEmpty(),
    handle = handle.orEmpty(),
    name = name.orEmpty(),
    avatarUrl = (profilePicture ?: profilePictureSnake).toDomain()?.bestUrl(),
    isVerified = verified == true,
)
