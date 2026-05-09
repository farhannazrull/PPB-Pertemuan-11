package com.farhan.marketku

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.farhan.marketku.ui.HomeScreen
import com.farhan.marketku.ui.ProductFormScreen
import com.farhan.marketku.ui.ProductViewModel
import com.farhan.marketku.ui.ProductViewModelFactory
import com.farhan.marketku.ui.theme.MarketKuTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val app = application as MarketKuApplication
        setContent {
            MarketKuTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    val navController = rememberNavController()
                    val viewModel: ProductViewModel = viewModel(
                        factory = ProductViewModelFactory(app.repository)
                    )

                    NavHost(navController = navController, startDestination = "home") {
                        composable("home") {
                            HomeScreen(
                                viewModel = viewModel,
                                onAddProduct = { navController.navigate("add") },
                                onEditProduct = { id -> navController.navigate("edit/$id") }
                            )
                        }
                        composable("add") {
                            ProductFormScreen(
                                viewModel = viewModel,
                                productId = null,
                                onNavigateBack = { navController.popBackStack() }
                            )
                        }
                        composable(
                            route = "edit/{id}",
                            arguments = listOf(navArgument("id") { type = NavType.IntType })
                        ) { backStackEntry ->
                            val id = backStackEntry.arguments?.getInt("id")
                            ProductFormScreen(
                                viewModel = viewModel,
                                productId = id,
                                onNavigateBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
