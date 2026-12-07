package com.sona.core.common.domain.usecase.music

import com.sona.core.common.domain.repository.MusicRepository
import com.sona.core.common.model.Track
import javax.inject.Inject

class GetRelatedTracks @Inject constructor(
    private val repository: MusicRepository,
) {
    suspend operator fun invoke(
        trackId: String,
        limit: Int = 25,
        offset: Int = 0,
    ): Result<List<Track>> = repository.getRelatedTracks(
        trackId = trackId,
        limit = limit,
        offset = offset,
    )
}
