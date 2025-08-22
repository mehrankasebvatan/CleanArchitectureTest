package ir.kasebvatan.cleanarchitecturetest.store.data.repository

import arrow.core.Either
import ir.kasebvatan.cleanarchitecturetest.store.data.mapper.toNetworkError
import ir.kasebvatan.cleanarchitecturetest.store.data.remote.ProductsApi
import ir.kasebvatan.cleanarchitecturetest.store.domain.model.NetworkError
import ir.kasebvatan.cleanarchitecturetest.store.domain.model.Product
import ir.kasebvatan.cleanarchitecturetest.store.domain.repository.ProductsRepository
import javax.inject.Inject

class ProductsRepositoryImpl @Inject constructor(private val productsApi: ProductsApi) :
    ProductsRepository {
    override suspend fun getProducts(): Either<NetworkError, List<Product>> {
        return Either.catch {
            productsApi.getProducts()
        }.mapLeft { it.toNetworkError() }
    }
}