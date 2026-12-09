package com.sona.core.network.firebase.auth.di

import com.sona.core.network.firebase.auth.FirebaseAuthApi
import com.sona.core.network.firebase.auth.FirebaseAuthClient
import com.sona.core.network.firebase.auth.FirebaseAuthConfig
import dagger.Module
import dagger.Provides
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

/**
 * Builds a dedicated Retrofit client for Firebase.
 *
 * The consumer must provide a [FirebaseAuthConfig] binding, so the API key stays
 * outside of source control.
 */
@Module
object FirebaseAuthModule {

    @Provides
    @Singleton
    fun provideFirebaseAuthApi(config: FirebaseAuthConfig): FirebaseAuthApi {
        val client = OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .retryOnConnectionFailure(true)
            .build()

        return Retrofit.Builder()
            .baseUrl(config.baseUrl)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(FirebaseAuthApi::class.java)
    }

    @Provides
    @Singleton
    fun provideFirebaseAuthClient(
        api: FirebaseAuthApi,
        config: FirebaseAuthConfig,
    ): FirebaseAuthClient = FirebaseAuthClient(api = api, config = config)
}
