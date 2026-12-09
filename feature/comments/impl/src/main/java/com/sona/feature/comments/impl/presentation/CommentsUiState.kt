package com.sona.feature.comments.impl.presentation

import com.sona.core.common.model.Comment

data class CommentsUiState(
    val trackId: String = "",
    val trackTitle: String = "",
    val comments: List<Comment> = emptyList(),
    val draft: String = "",
    val isLoading: Boolean = true,
    val isPosting: Boolean = false,
    val error: String? = null,
) {
    val canSubmit: Boolean get() = draft.isNotBlank() && !isPosting
    val isEmpty: Boolean get() = !isLoading && error == null && comments.isEmpty()
}
