package com.geral.pruebatecnica.data.network

import retrofit2.http.GET

interface ApiService {
    @GET("categories")
    suspend fun getAllCategories():List<String>
}