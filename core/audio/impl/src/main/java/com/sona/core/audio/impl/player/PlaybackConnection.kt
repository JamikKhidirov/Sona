package com.sona.core.audio.impl.player

import android.content.ComponentName
import android.content.Context
import androidx.core.content.ContextCompat
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import com.google.common.util.concurrent.ListenableFuture
import com.sona.core.audio.impl.service.PlaybackService
import com.sona.core.common.di.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Binds a [MediaController] to [PlaybackService] so the service can promote
 * playback to a foreground media session and publish system media controls.
 */
@Singleton
class PlaybackConnection @Inject constructor(
    @param:ApplicationContext private val context: Context,
) {

    private var future: ListenableFuture<MediaController>? = null
    private var controller: MediaController? = null

    fun connect() {
        if (future != null) return
        val token = SessionToken(context, ComponentName(context, PlaybackService::class.java))
        val pending = MediaController.Builder(context, token).buildAsync()
        future = pending
        pending.addListener(
            {
                controller = runCatching { pending.get() }.getOrNull()
            },
            ContextCompat.getMainExecutor(context),
        )
    }

    fun release() {
        future?.let(MediaController::releaseFuture)
        future = null
        controller = null
    }
}
