package com.example.examendcmm.data.model

import com.google.gson.annotations.SerializedName

data class ProductsResponse(
    val page: Int?,
    val per_page: Int?,
    val total: Int?,
    val total_pages: Int?,

    @SerializedName("data")
    val data: List<Product>?,

    @SerializedName("results")
    val results: List<Product>?
) {
    fun products(): List<Product> = data ?: results ?: emptyList()
}
