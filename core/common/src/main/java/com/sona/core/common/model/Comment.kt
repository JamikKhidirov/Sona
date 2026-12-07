package com.sona.core.common.model

data class Comment(
    val id: String,
    val message: String,
    val user: Artist? = null,
    val createdAt: String? = null,
    val replyCount: Int = 0,
    val isEdited: Boolean = false,
    val reactCount: Int = 0,
) {
    val authorName: String get() = user?.displayName ?: "Audius listener"
    val avatarUrl: String? get() = user?.avatarUrl
}
