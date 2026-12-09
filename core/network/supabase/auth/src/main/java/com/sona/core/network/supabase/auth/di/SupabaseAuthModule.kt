package com.sona.core.network.supabase.auth.di

import com.sona.core.network.supabase.auth.SupabaseAuthApi
import com.sona.core.network.supabase.auth.SupabaseAuthClient
import com.sona.core.network.supabase.auth.SupabaseAuthConfig
import dagger.Module
import dagger.Provides
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

/**
 * Builds a dedicated Retrofit client for Supabase Auth.
 *
 * The consumer must provide a [SupabaseAuthConfig] binding with the project URL
 * and anon key.
 */
@Module
object SupabaseAuthModule {

    @Provides
    @Singleton
    fun provideSupabaseAuthApi(config: SupabaseAuthConfig): SupabaseAuthApi {
        val client = OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .retryOnConnectionFailure(true)
            .build()

        return Retrofit.Builder()
            .baseUrl(config.authBaseUrl)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(SupabaseAuthApi::class.java)
    }

    @Provides
    @Singleton
    fun provideSupabaseAuthClient(
        api: SupabaseAuthApi,
        config: SupabaseAuthConfig,
    ): SupabaseAuthClient = SupabaseAuthClient(api = api, config = config)
}
