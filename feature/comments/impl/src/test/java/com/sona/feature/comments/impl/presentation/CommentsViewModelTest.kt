package com.sona.feature.comments.impl.presentation

import com.sona.core.common.domain.repository.MusicRepository
import com.sona.core.common.domain.usecase.music.GetTrackComments
import com.sona.core.common.domain.usecase.music.PostTrackComment
import com.sona.core.common.model.Artist
import com.sona.core.common.model.Comment
import com.sona.core.common.model.Playlist
import com.sona.core.common.model.SearchResult
import com.sona.core.common.model.Track
import intent.CommentsIntent
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import model.CommentsEffect
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CommentsViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val repository = FakeMusicRepository()

    private fun viewModel() = CommentsViewModel(
        getTrackComments = GetTrackComments(repository),
        postTrackComment = PostTrackComment(repository),
    )

    @Test
    fun load_publishes_comments_and_title() = runTest(mainDispatcherRule.dispatcher) {
        repository.comments = Result.success(
            listOf(Comment(id = "c1", message = "First"), Comment(id = "c2", message = "Second")),
        )
        val viewModel = viewModel()

        viewModel.onIntent(CommentsIntent.Load(trackId = "t1", trackTitle = "Track"))
        advanceUntilIdle()

        val state = viewModel.state.value
        assertEquals(listOf("c1", "c2"), state.comments.map(Comment::id))
        assertEquals("t1", state.trackId)
        assertEquals("Track", state.trackTitle)
        assertFalse(state.isLoading)
        assertNull(state.error)
        assertEquals(50, repository.lastCommentsLimit)
    }

    @Test
    fun load_failure_exposes_message_and_retry_reloads() = runTest(mainDispatcherRule.dispatcher) {
        repository.comments = Result.failure(IllegalStateException("offline"))
        val viewModel = viewModel()

        viewModel.onIntent(CommentsIntent.Load("t1"))
        advanceUntilIdle()

        assertEquals("offline", viewModel.state.value.error)
        assertFalse(viewModel.state.value.isLoading)

        repository.comments = Result.success(listOf(Comment(id = "c1", message = "Back")))
        viewModel.onIntent(CommentsIntent.Retry)
        advanceUntilIdle()

        assertEquals(listOf("c1"), viewModel.state.value.comments.map(Comment::id))
        assertEquals(2, repository.commentCalls)
    }

    @Test
    fun submit_posts_comment_prepends_it_and_clears_draft() = runTest(mainDispatcherRule.dispatcher) {
        repository.comments = Result.success(listOf(Comment(id = "c1", message = "Old")))
        val viewModel = viewModel()

        val effects = mutableListOf<CommentsEffect>()
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) {
            viewModel.effects.collect { effects += it }
        }
        runCurrent()

        viewModel.onIntent(CommentsIntent.Load("t1"))
        advanceUntilIdle()
        viewModel.onIntent(CommentsIntent.UpdateDraft("  Hello  "))
        viewModel.onIntent(CommentsIntent.Submit)
        advanceUntilIdle()

        val state = viewModel.state.value
        assertEquals(listOf("c-new", "c1"), state.comments.map(Comment::id))
        assertEquals("", state.draft)
        assertFalse(state.isPosting)
        assertEquals("Hello", repository.lastPostedMessage)
        assertEquals("t1", repository.lastPostedTrackId)
        assertEquals(listOf(CommentsEffect.Message("Комментарий опубликован")), effects)
    }

    @Test
    fun blank_draft_is_not_submitted() = runTest(mainDispatcherRule.dispatcher) {
        repository.comments = Result.success(emptyList())
        val viewModel = viewModel()
        viewModel.onIntent(CommentsIntent.Load("t1"))
        advanceUntilIdle()

        viewModel.onIntent(CommentsIntent.UpdateDraft("   "))
        viewModel.onIntent(CommentsIntent.Submit)
        advanceUntilIdle()

        assertEquals(0, repository.postCalls)
        assertFalse(viewModel.state.value.isPosting)
    }

    @Test
    fun failed_post_keeps_draft_and_emits_message() = runTest(mainDispatcherRule.dispatcher) {
        repository.comments = Result.success(emptyList())
        repository.postResult = Result.failure(IllegalStateException("unauthorized"))
        val viewModel = viewModel()

        val effects = mutableListOf<CommentsEffect>()
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) {
            viewModel.effects.collect { effects += it }
        }
        runCurrent()

        viewModel.onIntent(CommentsIntent.Load("t1"))
        advanceUntilIdle()
        viewModel.onIntent(CommentsIntent.UpdateDraft("Hello"))
        viewModel.onIntent(CommentsIntent.Submit)
        advanceUntilIdle()

        assertEquals("Hello", viewModel.state.value.draft)
        assertFalse(viewModel.state.value.isPosting)
        assertEquals(listOf<CommentsEffect>(CommentsEffect.Message("unauthorized")), effects)
    }

    @Test
    fun draft_is_capped_at_max_length() = runTest(mainDispatcherRule.dispatcher) {
        val viewModel = viewModel()

        viewModel.onIntent(CommentsIntent.UpdateDraft("a".repeat(501)))

        assertEquals("", viewModel.state.value.draft)
        viewModel.onIntent(CommentsIntent.UpdateDraft("a".repeat(500)))
        assertEquals(500, viewModel.state.value.draft.length)
        assertTrue(viewModel.state.value.canSubmit)
    }

    private class FakeMusicRepository : MusicRepository {
        var comments: Result<List<Comment>> = Result.success(emptyList())
        var postResult: Result<Comment> = Result.success(Comment(id = "c-new", message = "Hello"))
        var commentCalls = 0
        var postCalls = 0
        var lastCommentsLimit: Int? = null
        var lastPostedTrackId: String? = null
        var lastPostedMessage: String? = null

        override suspend fun getTrackComments(
            trackId: String,
            limit: Int,
            offset: Int,
        ): Result<List<Comment>> {
            commentCalls++
            lastCommentsLimit = limit
            return comments
        }

        override suspend fun postTrackComment(
            trackId: String,
            message: String,
            parentId: String?,
        ): Result<Comment> {
            postCalls++
            lastPostedTrackId = trackId
            lastPostedMessage = message
            return postResult
        }

        override suspend fun getTrending(
            genre: String?,
            time: String,
            limit: Int,
            offset: Int,
        ): Result<List<Track>> = error("unused")

        override suspend fun getUndergroundTrending(limit: Int, offset: Int): Result<List<Track>> =
            error("unused")

        override suspend fun search(query: String, limit: Int): Result<SearchResult> = error("unused")

        override suspend fun searchSuggestions(query: String, limit: Int): Result<List<String>> =
            error("unused")

        override suspend fun getTrack(trackId: String): Result<Track> = error("unused")

        override suspend fun getRelatedTracks(
            trackId: String,
            limit: Int,
            offset: Int,
        ): Result<List<Track>> = error("unused")

        override suspend fun getUser(userId: String): Result<Artist> = error("unused")

        override suspend fun getUserTracks(
            userId: String,
            limit: Int,
            offset: Int,
        ): Result<List<Track>> = error("unused")

        override suspend fun getUserPlaylists(
            userId: String,
            limit: Int,
            offset: Int,
        ): Result<List<Playlist>> = error("unused")

        override suspend fun getUserFavorites(
            userId: String,
            limit: Int,
            offset: Int,
        ): Result<List<Track>> = error("unused")

        override suspend fun getPlaylist(playlistId: String): Result<Playlist> = error("unused")

        override suspend fun getPlaylistTracks(playlistId: String): Result<List<Track>> =
            error("unused")

        override suspend fun getTrendingPlaylists(
            time: String,
            limit: Int,
            offset: Int,
        ): Result<List<Playlist>> = error("unused")

        override suspend fun getCurrentUser(): Result<Artist> = error("unused")
    }
}
