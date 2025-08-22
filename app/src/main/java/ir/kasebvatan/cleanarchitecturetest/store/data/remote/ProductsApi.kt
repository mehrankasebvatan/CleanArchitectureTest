package ir.kasebvatan.cleanarchitecturetest.store.data.remote

import ir.kasebvatan.cleanarchitecturetest.store.domain.model.Product
import retrofit2.http.GET

interface ProductsApi {

    @GET("products")
    suspend fun getProducts(): List<Product>

}