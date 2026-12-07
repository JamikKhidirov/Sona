package com.sona.core.network.audius.dto

import com.google.gson.annotations.SerializedName

data class CommentDto(
    @SerializedName("id") val id: String? = null,
    @SerializedName("entity_id") val entityId: String? = null,
    @SerializedName("user_id") val userId: String? = null,
    @SerializedName("user") val user: UserDto? = null,
    @SerializedName("message") val message: String? = null,
    @SerializedName("created_at") val createdAt: String? = null,
    @SerializedName("updated_at") val updatedAt: String? = null,
    @SerializedName("reply_count") val replyCount: Int? = null,
    @SerializedName("is_edited") val isEdited: Boolean? = null,
    @SerializedName("is_current_user_reacted") val isReacted: Boolean? = null,
    @SerializedName("react_count") val reactCount: Int? = null,
)
