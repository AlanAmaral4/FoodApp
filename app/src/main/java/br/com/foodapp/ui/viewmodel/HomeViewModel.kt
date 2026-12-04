package br.com.foodapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.foodapp.dao.ProductDao
import br.com.foodapp.model.Product
import br.com.foodapp.sampledata.sampleSections
import br.com.foodapp.ui.screens.HomeScreenUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {
    private val dao = ProductDao()
    private val _uiState = MutableStateFlow(HomeScreenUiState())

    val uiState = _uiState.asStateFlow()

    init {
        // Fica escutando o DAO: toda vez que saveProduct() for chamado lá no formulário
        viewModelScope.launch {

            // este bloco recebe a nova lista (userProducts) automaticamente!
            dao.products().collect { products ->

                // "Novos produtos" só aparece quando há algo cadastrado
                val sections = if (products.isEmpty()) {
                    sampleSections
                } else {
                    mapOf("Novos produtos" to products) + sampleSections
                }

                _uiState.update { currentState ->
                    currentState.copy(
                        sections = sections,
                        searchProducts = filterProducts(
                            currentState.productSearchText,
                            sections
                        )
                    )
                }
            }
        }
    }

    private fun containsInNameOrDescription(
        product: Product,
        text: String
    ): Boolean {
        return product.name.contains(text, ignoreCase = true) ||
                product.description?.contains(text, ignoreCase = true) ?: false
    }

    private fun filterProducts(
        text: String,
        sections: Map<String, List<Product>>
    ): List<Product> {
        return if (text.isNotBlank()) {
            val allLoadedProducts = sections.values.flatten().distinct()
            allLoadedProducts.filter { product ->
                containsInNameOrDescription(product, text)
            }
        } else {
            emptyList()
        }
    }

    fun onSearchTextChange(newText: String) {
        _uiState.update { currentState ->
            currentState.copy(
                productSearchText = newText,
                searchProducts = filterProducts(
                    newText,
                    currentState.sections
                )
            )
        }
    }

}