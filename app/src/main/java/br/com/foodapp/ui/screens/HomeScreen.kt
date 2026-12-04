package br.com.foodapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import br.com.foodapp.model.Product
import br.com.foodapp.sampledata.sampleSections
import br.com.foodapp.ui.component.ProductItemCard
import br.com.foodapp.ui.component.ProductSection
import br.com.foodapp.ui.component.SearchTextField
import br.com.foodapp.ui.theme.FoodAppTheme
import br.com.foodapp.ui.viewmodel.HomeViewModel


data class HomeScreenUiState(
    val sections: Map<String, List<Product>> = mapOf(),
    val productSearchText: String = "",
    val searchProducts: List<Product> = listOf()
) {
    fun isVisibleSection() = productSearchText.isBlank()
}


@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    HomeScreen(
        modifier = modifier,
        state = state,
        onTextChange = viewModel::onSearchTextChange
    )
}


@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    state: HomeScreenUiState = HomeScreenUiState(),
    onTextChange: (String) -> Unit = {}
) {

    Column(
        modifier = modifier
    ) {
        SearchTextField(
            text = state.productSearchText,
            onTextChange = onTextChange
        )
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            if (state.isVisibleSection()) {
                for (section in state.sections) {
                    val title = section.key
                    val products = section.value
                    item {
                        ProductSection(
                            title = title,
                            prods = products
                        )
                    }
                }
            } else {
                items(state.searchProducts) { product ->
                    ProductItemCard(
                        product = product,
                        modifier = Modifier
                            .padding(horizontal = 16.dp)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    FoodAppTheme() {
        Scaffold { paddingValues ->
            HomeScreen(
                Modifier.padding(paddingValues),
                state = HomeScreenUiState(
                    sections = sampleSections
                )
            )
        }

    }
}