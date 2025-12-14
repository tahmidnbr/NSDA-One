package com.example.practiceone.product

class Repository {
    suspend fun getProducts(): List<Product> {
        return ApiClient.api.getProducts()
    }
}