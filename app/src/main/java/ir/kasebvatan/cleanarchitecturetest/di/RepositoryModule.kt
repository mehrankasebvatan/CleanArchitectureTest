package ir.kasebvatan.cleanarchitecturetest.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import ir.kasebvatan.cleanarchitecturetest.store.data.repository.ProductsRepositoryImpl
import ir.kasebvatan.cleanarchitecturetest.store.domain.repository.ProductsRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindProductsRepository(impl: ProductsRepositoryImpl): ProductsRepository


}