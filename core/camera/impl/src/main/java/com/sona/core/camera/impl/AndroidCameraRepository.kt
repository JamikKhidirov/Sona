package com.sona.core.camera.impl

import android.content.Context
import android.hardware.camera2.CameraCharacteristics
import android.hardware.camera2.CameraManager
import com.sona.core.camera.api.CameraInfo
import com.sona.core.camera.api.CameraLens
import com.sona.core.camera.api.CameraRepository
import com.sona.core.common.coroutines.DispatcherProvider
import com.sona.core.common.di.ApplicationContext
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

/** Reads camera metadata from the platform `CameraManager`. */
@Singleton
class AndroidCameraRepository @Inject constructor(
    @ApplicationContext private val context: Context,
    private val dispatchers: DispatcherProvider,
) : CameraRepository {

    override suspend fun getCameras(): List<CameraInfo> = withContext(dispatchers.default) {
        val manager = context.getSystemService(Context.CAMERA_SERVICE) as? CameraManager
            ?: return@withContext emptyList()

        runCatching {
            manager.cameraIdList.map { id -> manager.getCameraCharacteristics(id).toCameraInfo(id) }
        }.getOrDefault(emptyList())
    }
}

private fun CameraCharacteristics.toCameraInfo(id: String): CameraInfo = CameraInfo(
    id = id,
    lens = get(CameraCharacteristics.LENS_FACING).toCameraLens(),
    hasFlash = get(CameraCharacteristics.FLASH_INFO_AVAILABLE) == true,
    maxDigitalZoom = get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM) ?: 1f,
    focalLengths = get(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS)?.toList().orEmpty(),
)

internal fun Int?.toCameraLens(): CameraLens = when (this) {
    CameraCharacteristics.LENS_FACING_BACK -> CameraLens.BACK
    CameraCharacteristics.LENS_FACING_FRONT -> CameraLens.FRONT
    CameraCharacteristics.LENS_FACING_EXTERNAL -> CameraLens.EXTERNAL
    else -> CameraLens.UNKNOWN
}
