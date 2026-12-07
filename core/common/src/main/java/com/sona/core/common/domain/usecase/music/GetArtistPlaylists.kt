package com.sona.core.common.domain.usecase.music

import com.sona.core.common.domain.repository.MusicRepository
import com.sona.core.common.model.Playlist
import javax.inject.Inject

class GetArtistPlaylists @Inject constructor(
    private val repository: MusicRepository,
) {
    suspend operator fun invoke(
        userId: String,
        limit: Int = 50,
        offset: Int = 0,
    ): Result<List<Playlist>> = repository.getUserPlaylists(
        userId = userId,
        limit = limit,
        offset = offset,
    )
}
