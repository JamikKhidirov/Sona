package com.sona.feature.comments.impl.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sona.core.common.domain.usecase.music.GetTrackComments
import com.sona.core.common.domain.usecase.music.PostTrackComment
import intent.CommentsIntent
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import model.CommentsEffect
import javax.inject.Inject

class CommentsViewModel @Inject constructor(
    private val getTrackComments: GetTrackComments,
    private val postTrackComment: PostTrackComment,
) : ViewModel() {

    private val _state = MutableStateFlow(CommentsUiState())
    val state: StateFlow<CommentsUiState> = _state.asStateFlow()

    private val _effects = MutableSharedFlow<CommentsEffect>(extraBufferCapacity = 4)
    val effects: SharedFlow<CommentsEffect> = _effects.asSharedFlow()

    private var loadJob: Job? = null

    fun onIntent(intent: CommentsIntent) {
        when (intent) {
            is CommentsIntent.Load -> {
                _state.update {
                    it.copy(trackId = intent.trackId, trackTitle = intent.trackTitle)
                }
                loadComments(intent.trackId)
            }
            is CommentsIntent.UpdateDraft -> {
                if (intent.text.length <= MAX_COMMENT_LENGTH) {
                    _state.update { it.copy(draft = intent.text) }
                }
            }
            CommentsIntent.Submit -> submit()
            CommentsIntent.Retry -> {
                val trackId = _state.value.trackId
                if (trackId.isNotBlank()) loadComments(trackId)
            }
        }
    }

    private fun loadComments(trackId: String) {
        loadJob?.cancel()
        loadJob = viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            getTrackComments(trackId = trackId, limit = 50)
                .onSuccess { comments ->
                    _state.update {
                        it.copy(
                            comments = comments,
                            isLoading = false,
                            error = null,
                        )
                    }
                }
                .onFailure { throwable ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = throwable.message ?: "Не удалось загрузить комментарии.",
                        )
                    }
                }
        }
    }

    private fun submit() {
        val snapshot = _state.value
        val text = snapshot.draft.trim()
        if (text.isEmpty() || snapshot.isPosting || snapshot.trackId.isBlank()) return

        viewModelScope.launch {
            _state.update { it.copy(isPosting = true) }
            postTrackComment(trackId = snapshot.trackId, message = text)
                .onSuccess { comment ->
                    _state.update {
                        it.copy(
                            isPosting = false,
                            draft = "",
                            comments = listOf(comment) + it.comments,
                        )
                    }
                    _effects.emit(CommentsEffect.Message("Комментарий опубликован"))
                }
                .onFailure { throwable ->
                    _state.update { it.copy(isPosting = false) }
                    _effects.emit(
                        CommentsEffect.Message(
                            throwable.message ?: "Не удалось отправить комментарий.",
                        ),
                    )
                }
        }
    }

    private companion object {
        const val MAX_COMMENT_LENGTH = 500
    }
}
