package com.example.restfulapi_frontend

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // Base URL trỏ đến máy tính host (Server Spring Boot) qua Android Emulator
    private const val BASE_URL = "http://10.0.2.2:8080/" 

    val instance: CategoryService by lazy {
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        retrofit.create(CategoryService::class.java)
    }
}