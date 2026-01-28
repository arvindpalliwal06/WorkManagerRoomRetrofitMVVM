package com.workmanagerroomretrofit.data.remote

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    const val BASE_URL = "https://dummyjson.com/"

    val logging = HttpLoggingInterceptor().apply {
     this.level = HttpLoggingInterceptor.Level.BODY
    }
    val httpClient = OkHttpClient.Builder().addInterceptor(logging).build()
    val retrofitApi by lazy {
        Retrofit.Builder().baseUrl(BASE_URL).client(httpClient).addConverterFactory(
            GsonConverterFactory.create()).build().create(ApiInterface::class.java)
    }
}