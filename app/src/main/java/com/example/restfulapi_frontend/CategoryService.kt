package com.example.restfulapi_frontend

import retrofit2.Call
import retrofit2.http.GET

interface CategoryService {
    
    // Định nghĩa cuộc gọi GET tới endpoint /api/v1/categories
    @GET("api/v1/categories")
    fun getCategories(): Call<List<Category>> 
}