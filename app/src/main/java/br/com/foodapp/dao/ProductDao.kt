package br.com.foodapp.dao

import android.util.Log
import br.com.foodapp.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ProductDao {
    companion object {
        private val _products = MutableStateFlow<List<Product>>(emptyList())
    }

    fun products() = _products.asStateFlow()

    fun save(prod: Product) {
        _products.update { currentList ->
            currentList + prod
        }
    }


}