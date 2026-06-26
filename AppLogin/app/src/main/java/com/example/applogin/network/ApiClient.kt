package com.example.applogin.network

import com.example.applogin.service.ApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


object ApiClient {
    private val URL = "http://172.16.40.164:8080/"

    val instance : ApiService by lazy {
        val retrofit = Retrofit.Builder()
            .baseUrl( URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            retrofit.create(ApiService::class.java)

    }
}
