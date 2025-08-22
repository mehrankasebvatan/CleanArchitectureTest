package ir.kasebvatan.cleanarchitecturetest.store.domain.repository

import arrow.core.Either
import ir.kasebvatan.cleanarchitecturetest.store.domain.model.NetworkError
import ir.kasebvatan.cleanarchitecturetest.store.domain.model.Product

interface ProductsRepository {
    suspend fun getProducts(): Either<NetworkError, List<Product>>
}