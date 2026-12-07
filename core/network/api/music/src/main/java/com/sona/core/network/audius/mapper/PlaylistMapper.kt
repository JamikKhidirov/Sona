package com.sona.core.network.audius.mapper

import com.sona.core.common.model.Playlist
import com.sona.core.network.audius.dto.PlaylistDto

fun PlaylistDto.toDomain(): Playlist = Playlist(
    id = id ?: playlistId.orEmpty(),
    name = playlistName?.takeIf { it.isNotBlank() } ?: "Untitled playlist",
    ownerName = user?.toDomain()?.displayName,
    artworkUrl = artwork.toDomain()?.bestUrl(),
    description = description,
    trackCount = trackCount ?: tracks?.size ?: 0,
    playCount = playCount ?: 0L,
    isAlbum = isAlbum == true,
    tracks = tracks.orEmpty().mapNotNull { it.toDomainOrNull() },
)
