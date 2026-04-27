package com.example.ravenchallenge.architecture.di

import com.example.ravenchallenge.BuildConfig
import com.example.ravenchallenge.architecture.data.local.room.HitsDao
import com.example.ravenchallenge.architecture.data.net.HackerNewsApiService
import com.example.ravenchallenge.architecture.data.repository.HackerNewsRepositoryImpl
import com.example.ravenchallenge.architecture.domain.HackerNewsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import kotlin.jvm.java

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    fun provideLoggingInterceptor(): HttpLoggingInterceptor {
        return HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
    }

    @Provides
    fun provideOkHttpClient(
        logging: HttpLoggingInterceptor
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()
    }

    @Provides
    fun provideRetrofit(
        client: OkHttpClient
    ): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BuildConfig.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
    }

    @Provides
    fun provideRepository(
        apiService: HackerNewsApiService,
        hitsDao: HitsDao
    ): HackerNewsRepository {
        return HackerNewsRepositoryImpl(apiService, hitsDao)
    }

    @Provides
    fun provideApiService(
        retrofit: Retrofit
    ): HackerNewsApiService {
        return retrofit.create(HackerNewsApiService::class.java)
    }
}