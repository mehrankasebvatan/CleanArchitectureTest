package ir.kasebvatan.cleanarchitecturetest.store.presentation.products_screen

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import ir.kasebvatan.cleanarchitecturetest.store.domain.repository.ProductsRepository
import ir.kasebvatan.cleanarchitecturetest.store.presentation.util.sendEvent
import ir.kasebvatan.cleanarchitecturetest.util.Event
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductsViewModel @Inject constructor(
    private val productsRepository: ProductsRepository
) : ViewModel() {
    private val _state = MutableStateFlow(ProductsViewState())
    val state = _state.asStateFlow()

    init {
        getProducts()
    }

    fun getProducts() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            productsRepository.getProducts()
                .onRight { productsList ->
                    _state.update {
                        it.copy(products = productsList)
                    }
                    Log.i("onRight", productsList.toString())
                }.onLeft { error ->
                    _state.update {
                        it.copy(error = error.error.message)
                    }
                    sendEvent(Event.Toast(error.error.message))
                    Log.i("onLeft", error.error.message)

                }
            _state.update { it.copy(isLoading = false) }
        }
    }


}