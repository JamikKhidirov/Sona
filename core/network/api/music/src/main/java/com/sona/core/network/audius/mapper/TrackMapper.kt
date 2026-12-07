package com.sona.core.network.audius.mapper

import com.sona.core.common.model.Track
import com.sona.core.network.audius.dto.TrackDto

fun TrackDto.toDomainOrNull(): Track? {
    val trackId = id ?: return null
    return Track(
        id = trackId,
        title = title?.takeIf { it.isNotBlank() } ?: "Untitled",
        artist = user?.toDomain() ?: UnknownArtist,
        artworkUrl = artwork.toDomain()?.bestUrl(),
        genre = genre,
        mood = mood,
        durationSeconds = duration ?: 0,
        playCount = playCount ?: 0L,
        favoriteCount = favoriteCount ?: 0L,
        repostCount = repostCount ?: 0L,
        commentCount = commentCount ?: 0L,
        description = description,
        isStreamable = isStreamable != false,
        releaseDate = releaseDate,
        permalink = permalink,
    )
}
