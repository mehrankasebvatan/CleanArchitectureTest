package ir.kasebvatan.cleanarchitecturetest.store.data.mapper

import coil.network.HttpException
import ir.kasebvatan.cleanarchitecturetest.store.domain.model.ApiError
import ir.kasebvatan.cleanarchitecturetest.store.domain.model.NetworkError
import okio.IOException

fun Throwable.toNetworkError(): NetworkError {
    val error = when (this) {
        is IOException -> ApiError.NetworkError
        is HttpException -> ApiError.UnknownResponse
        else -> ApiError.UnknownError
    }

    return NetworkError(error, this)
}