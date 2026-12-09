package intent

sealed interface CommentsIntent {
    data class Load(
        val trackId: String,
        val trackTitle: String = "",
    ) : CommentsIntent

    data class UpdateDraft(val text: String) : CommentsIntent

    data object Submit : CommentsIntent

    data object Retry : CommentsIntent
}
