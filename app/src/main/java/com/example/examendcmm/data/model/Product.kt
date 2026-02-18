package com.example.examendcmm.data.model

import com.google.gson.annotations.SerializedName

data class Product(
    val id: Int?,
    @SerializedName("_id") val mongoId: String?,
    val name: String,
    val description: String,
    val price: String?,
    val category: String?,
    val image: String?,
    val active: Boolean?
)
