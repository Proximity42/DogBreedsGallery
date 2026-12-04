package com.example.dogbreedsgallery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.dogbreedsgallery.data.model.BreedEntity
import com.example.dogbreedsgallery.di.AppDependencies
import com.example.dogbreedsgallery.ui.components.BreedCard
import com.example.dogbreedsgallery.ui.screens.BreedDetailScreen
import com.example.dogbreedsgallery.ui.screens.BreedDetailViewModel
import com.example.dogbreedsgallery.ui.screens.BreedsScreen
import com.example.dogbreedsgallery.ui.screens.BreedsViewModel
import com.example.dogbreedsgallery.ui.screens.FavoritesScreen
import com.example.dogbreedsgallery.ui.screens.FavoritesViewModel
import com.example.dogbreedsgallery.ui.theme.DogBreedsGalleryTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DogBreedsGalleryTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BreedsScreenDemo(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

object Routes {
    const val BREEDS = "breeds"
    const val DETAIL = "detail/{breedId}"
    const val FAVORITES = "favorites"

    fun detail(breedId: Int) = "detail/$breedId"
}

@Composable
fun BreedsScreenDemo(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val context = LocalContext.current
    val repository = remember { AppDependencies.getRepository(context) }

    NavHost(
        navController = navController,
        startDestination = Routes.BREEDS
    ) {
        composable(Routes.BREEDS) {
            val viewModel: BreedsViewModel = viewModel(
                factory = BreedsViewModel.Factory(repository)
            )
            BreedsScreen(
                viewModel = viewModel,
                onBreedClick = { breedId ->
                    navController.navigate(Routes.detail(breedId))
                },
                onFavoritesClick = {
                    navController.navigate(Routes.FAVORITES)
                }
            )
        }

        composable(
            route = Routes.DETAIL,
            arguments = listOf(
                navArgument("breedId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val breedId = backStackEntry.arguments?.getInt("breedId") ?: return@composable
            val viewModel: BreedDetailViewModel = viewModel(
                factory = BreedDetailViewModel.Factory(repository, breedId)
            )
            BreedDetailScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.FAVORITES) {
            val viewModel: FavoritesViewModel = viewModel(
                factory = FavoritesViewModel.Factory(repository)
            )
            FavoritesScreen(
                viewModel = viewModel,
                onBreedClick = { breedId ->
                    navController.navigate(Routes.detail(breedId))
                },
                onBack = { navController.popBackStack() }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    DogBreedsGalleryTheme {
    }
}