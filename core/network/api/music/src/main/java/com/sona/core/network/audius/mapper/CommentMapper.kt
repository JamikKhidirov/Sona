package com.sona.core.network.audius.mapper

import com.sona.core.common.model.Comment
import com.sona.core.network.audius.dto.CommentDto

fun CommentDto.toDomainOrNull(): Comment? {
    val commentId = id ?: return null
    val text = message?.takeIf { it.isNotBlank() } ?: return null
    return Comment(
        id = commentId,
        message = text,
        user = user?.toDomain(),
        createdAt = createdAt,
        replyCount = replyCount ?: 0,
        isEdited = isEdited == true,
        reactCount = reactCount ?: 0,
    )
}
