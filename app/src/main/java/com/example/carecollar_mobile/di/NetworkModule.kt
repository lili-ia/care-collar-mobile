package com.example.carecollar_mobile.di

import com.example.carecollar_mobile.BuildConfig
import com.example.carecollar_mobile.data.remote.api.AuthApi
import com.example.carecollar_mobile.data.remote.api.CollarApi
import com.example.carecollar_mobile.data.remote.api.HealthApi
import com.example.carecollar_mobile.data.remote.api.NotificationApi
import com.example.carecollar_mobile.data.remote.api.PetApi
import com.example.carecollar_mobile.data.remote.api.ThresholdApi
import com.example.carecollar_mobile.data.remote.interceptor.AuthInterceptor
import com.google.gson.GsonBuilder
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val networkModule = module {

    single {
        OkHttpClient.Builder()
            .addInterceptor(get<AuthInterceptor>())
            .addInterceptor(
                HttpLoggingInterceptor().apply {
                    level = if (BuildConfig.DEBUG) {
                        HttpLoggingInterceptor.Level.BODY
                    } else {
                        HttpLoggingInterceptor.Level.NONE
                    }
                }
            )
            .build()
    }

    single {
        Retrofit.Builder()
            .baseUrl(BuildConfig.API_BASE_URL)
            .client(get())
            .addConverterFactory(GsonConverterFactory.create(GsonBuilder().create()))
            .build()
    }

    single<AuthApi> { get<Retrofit>().create(AuthApi::class.java) }
    single<PetApi> { get<Retrofit>().create(PetApi::class.java) }
    single<CollarApi> { get<Retrofit>().create(CollarApi::class.java) }
    single<HealthApi> { get<Retrofit>().create(HealthApi::class.java) }
    single<NotificationApi> { get<Retrofit>().create(NotificationApi::class.java) }
    single<ThresholdApi> { get<Retrofit>().create(ThresholdApi::class.java) }

    single { AuthInterceptor(get()) }
}
