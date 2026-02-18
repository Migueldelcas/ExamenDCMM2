package com.example.examendcmm.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.examendcmm.presentation.viewmodel.ProductViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductScreen(viewModel: ProductViewModel = viewModel()) {

    val loading = viewModel.isLoading
    val error = viewModel.errorMessage
    val products = viewModel.products

    Scaffold(
        topBar = { TopAppBar(title = { Text("Productos") }) }
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            when {
                loading -> {
                    CircularProgressIndicator(modifier = Modifier.padding(16.dp))
                }

                error != null -> {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "Error: $error")
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(onClick = { viewModel.fetchProducts() }) {
                            Text("Reintentar")
                        }
                    }
                }

                else -> {
                    LazyColumn {
                        items(products) { p ->
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(text = p.name, style = MaterialTheme.typography.titleMedium)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(text = p.description, style = MaterialTheme.typography.bodyMedium)
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(text = "Precio: ${p.price ?: "-"}")
                                Divider(modifier = Modifier.padding(top = 12.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}
