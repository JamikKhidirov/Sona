package com.sona.core.camera.impl.di

import com.sona.core.camera.api.CameraRepository
import com.sona.core.camera.impl.AndroidCameraRepository
import dagger.Binds
import dagger.Module
import javax.inject.Singleton

@Module
abstract class CameraModule {

    @Binds
    @Singleton
    abstract fun bindCameraRepository(impl: AndroidCameraRepository): CameraRepository
}
