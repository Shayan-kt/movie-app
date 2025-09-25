package com.example.movieapp.di

import com.example.movieapp.data.remote.MovieApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DaggerApiHandler {

    @Provides
    @Singleton
    fun providesClient(): OkHttpClient =
        OkHttpClient.Builder()
            .connectTimeout(10, TimeUnit.SECONDS)
            .readTimeout(10, TimeUnit.SECONDS)
            .writeTimeout(10, TimeUnit.SECONDS)
            .build()

    @Provides
    @Singleton
    fun providesMovieRetrofit(client: OkHttpClient) : Retrofit =
        Retrofit.Builder()
            .baseUrl("https://moviesapi.ir/api/v1/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides
    @Singleton
    fun movieApiService(retrofit: Retrofit) : MovieApiService =
        retrofit.create(MovieApiService::class.java)

}