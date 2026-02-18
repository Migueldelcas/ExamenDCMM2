package com.example.examendcmm.data.repository

import com.example.examendcmm.data.model.ProductsResponse
import com.example.examendcmm.data.remote.RetrofitInstance

class ProductRepository {

    suspend fun getProducts(): ProductsResponse {
        return RetrofitInstance.api.getProducts()
    }
}
