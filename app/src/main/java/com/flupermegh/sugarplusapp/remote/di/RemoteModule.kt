package com.flupermegh.sugarplusapp.remote.di

import android.content.Context
import com.flupermegh.sugarplusapp.remote.Host
import com.flupermegh.sugarplusapp.remote.api.SPlusApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RemoteModule {

    @Provides
    @Singleton
    @Named("SPlusApi")
    fun provideSPlusApiRetrofit(
        @ApplicationContext context: Context
    ): Retrofit {
        val client = OkHttpClient.Builder()
            .followRedirects(false)
            .build()

        return Retrofit.Builder()
            .baseUrl(Host.HOME_PATH)
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
    }

    @Singleton
    @Provides
    fun provideSPlusApiService(
        @Named("SPlusApi") retrofit: Retrofit,
    ): SPlusApi {
        return retrofit.create(SPlusApi::class.java)
    }

}