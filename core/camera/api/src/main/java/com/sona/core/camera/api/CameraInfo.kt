package com.sona.core.camera.api

/** Immutable description of a camera reported by the platform. */
data class CameraInfo(
    val id: String,
    val lens: CameraLens,
    val hasFlash: Boolean = false,
    val maxDigitalZoom: Float = 1f,
    val focalLengths: List<Float> = emptyList(),
) {
    val hasZoom: Boolean get() = maxDigitalZoom > 1f
}
