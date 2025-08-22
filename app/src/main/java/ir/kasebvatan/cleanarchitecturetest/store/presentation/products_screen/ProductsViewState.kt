package ir.kasebvatan.cleanarchitecturetest.store.presentation.products_screen

import ir.kasebvatan.cleanarchitecturetest.store.domain.model.Product

data class ProductsViewState(
    val isLoading: Boolean = false,
    val products: List<Product> = emptyList(),
    val error: String? = null
)