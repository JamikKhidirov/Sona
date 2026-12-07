package com.sona.music

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.sona.core.audio.impl.service.PlaybackService
import com.sona.feature.navigation.impl.presentation.SonaApp
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        requestNotificationPermission()
        keepPlaybackServiceAlive()
        handleOAuthIntent(intent)

        val factory = (application as SonaApplication).appComponent.viewModelFactory()
        setContent {
            SonaApp(viewModelFactory = factory)
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        handleOAuthIntent(intent)
    }

    private fun handleOAuthIntent(intent: Intent?) {
        val data: Uri = intent?.data ?: return
        if (data.scheme != "sona" || data.host != "oauth") return

        val code = data.getQueryParameter("code")
            ?: data.fragment?.let { fragment ->
                Uri.parse("?$fragment").getQueryParameter("code")
            }
            ?: return
        val state = data.getQueryParameter("state")
            ?: data.fragment?.let { fragment ->
                Uri.parse("?$fragment").getQueryParameter("state")
            }
            .orEmpty()

        lifecycleScope.launch {
            val repository = (application as SonaApplication).appComponent.audiusAuthRepository()
            val result = repository.completeAuthorization(code, state)
            val message = if (result.isSuccess) {
                "Вы вошли в Audius"
            } else {
                "Не удалось войти: ${result.exceptionOrNull()?.message.orEmpty()}"
            }
            Toast.makeText(this@MainActivity, message, Toast.LENGTH_LONG).show()
        }
    }

    private fun requestNotificationPermission() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return
        val granted = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.POST_NOTIFICATIONS,
        ) == PackageManager.PERMISSION_GRANTED
        if (!granted) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                NOTIFICATION_PERMISSION_REQUEST,
            )
        }
    }

    private fun keepPlaybackServiceAlive() {
        runCatching {
            startService(Intent(this, PlaybackService::class.java))
        }
    }

    private companion object {
        const val NOTIFICATION_PERMISSION_REQUEST = 1001
    }
}
