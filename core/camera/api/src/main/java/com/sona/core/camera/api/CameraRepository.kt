package com.sona.core.camera.api

/**
 * Read-only access to the device cameras.
 *
 * Implemented by `core:camera:impl` on top of `android.hardware.camera2`;
 * callers only see plain data, which keeps feature modules testable.
 */
interface CameraRepository {

    suspend fun getCameras(): List<CameraInfo>

    /**
     * Returns the first camera facing [lens], falling back to any available
     * camera when the requested one does not exist.
     */
    suspend fun getDefaultCamera(lens: CameraLens = CameraLens.BACK): CameraInfo? {
        val cameras = getCameras()
        return cameras.firstOrNull { it.lens == lens } ?: cameras.firstOrNull()
    }
}
