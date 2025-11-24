package com.example.nsda_one.product

import retrofit2.http.GET

interface ApiService {
    @GET("products/")
    suspend fun getProduts(): List<Product>

}