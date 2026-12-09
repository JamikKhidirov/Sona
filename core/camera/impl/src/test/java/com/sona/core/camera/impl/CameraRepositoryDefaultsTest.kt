package com.sona.core.camera.impl

import com.sona.core.camera.api.CameraInfo
import com.sona.core.camera.api.CameraLens
import com.sona.core.camera.api.CameraRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class CameraRepositoryDefaultsTest {

    private val back = CameraInfo(id = "0", lens = CameraLens.BACK, hasFlash = true)
    private val front = CameraInfo(id = "1", lens = CameraLens.FRONT)

    @Test
    fun default_camera_prefers_requested_lens() = runTest {
        val repository = FakeCameraRepository(listOf(back, front))

        assertEquals(back, repository.getDefaultCamera(CameraLens.BACK))
        assertEquals(front, repository.getDefaultCamera(CameraLens.FRONT))
    }

    @Test
    fun default_camera_falls_back_to_first_available() = runTest {
        val repository = FakeCameraRepository(listOf(front))

        assertEquals(front, repository.getDefaultCamera(CameraLens.BACK))
    }

    @Test
    fun default_camera_is_null_without_cameras() = runTest {
        val repository = FakeCameraRepository(emptyList())

        assertNull(repository.getDefaultCamera())
    }

    private class FakeCameraRepository(
        private val cameras: List<CameraInfo>,
    ) : CameraRepository {
        override suspend fun getCameras(): List<CameraInfo> = cameras
    }
}
