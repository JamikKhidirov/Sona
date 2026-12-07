package com.sona.core.common.domain.usecase.music

import com.sona.core.common.domain.repository.MusicRepository
import com.sona.core.common.model.Comment
import javax.inject.Inject

class GetTrackComments @Inject constructor(
    private val repository: MusicRepository,
) {
    suspend operator fun invoke(
        trackId: String,
        limit: Int = 25,
        offset: Int = 0,
    ): Result<List<Comment>> = repository.getTrackComments(
        trackId = trackId,
        limit = limit,
        offset = offset,
    )
}
