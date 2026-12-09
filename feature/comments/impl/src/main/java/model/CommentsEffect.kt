package model

sealed interface CommentsEffect {
    data class Message(val text: String) : CommentsEffect
}
