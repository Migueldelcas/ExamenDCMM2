package com.example.examendcmm.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examendcmm.data.model.Product
import com.example.examendcmm.data.repository.ProductRepository
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    private val repository = ProductRepository()

    var products by mutableStateOf<List<Product>>(emptyList())
        private set

    var isLoading by mutableStateOf(true)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    init {
        fetchProducts()
    }

    fun fetchProducts() {
        isLoading = true
        errorMessage = null

        viewModelScope.launch {
            try {
                val response = repository.getProducts()
                products = response.products() // usa el helper del paso 1 (data/results)
            } catch (e: Exception) {
                errorMessage = e.message ?: "Error desconocido"
                products = emptyList()
            } finally {
                isLoading = false
            }
        }
    }
}
