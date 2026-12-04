package br.com.foodapp.ui.activity

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import br.com.foodapp.ui.screens.HomeScreen
import br.com.foodapp.ui.theme.FoodAppTheme
import br.com.foodapp.ui.viewmodel.HomeViewModel

class MainActivity : ComponentActivity() {

    private val viewModel by viewModels<HomeViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FoodAppTheme {
                App(
                    onFabClick = {
                        val intent = Intent(this, ProductFormActivity::class.java)
                        startActivity(intent)
                    },
                    content = {
                        HomeScreen(viewModel = viewModel)
                    }
                )
            }
        }
    }
}

@Composable
fun App(
    onFabClick: () -> Unit = {},
    content: @Composable () -> Unit = {}
) {
    Scaffold(
        // Define o espaço que o componente vai ficar
        floatingActionButton = {

            // Esse é o componente
            FloatingActionButton(
                onClick = onFabClick
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = null
                )
            }
        }
    ) { paddingValues ->

        Box(
            modifier = Modifier.padding(paddingValues)
        ) {
            content()
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AppPreview() {
    FoodAppTheme {
        App()
    }
}