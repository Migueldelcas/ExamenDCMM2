package com.example.examendcmm.data.remote

import com.example.examendcmm.data.model.ProductsResponse
import retrofit2.http.GET

interface ProductApi {

    @GET("products")
    suspend fun getProducts(): ProductsResponse
}
