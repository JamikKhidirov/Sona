package com.sona.core.common.domain.usecase.music

import com.sona.core.common.domain.repository.MusicRepository
import com.sona.core.common.model.Comment
import javax.inject.Inject

/** Creates a comment on a track. Requires an authenticated Audius session. */
class PostTrackComment @Inject constructor(
    private val repository: MusicRepository,
) {
    suspend operator fun invoke(
        trackId: String,
        message: String,
        parentId: String? = null,
    ): Result<Comment> = repository.postTrackComment(
        trackId = trackId,
        message = message,
        parentId = parentId,
    )
}
