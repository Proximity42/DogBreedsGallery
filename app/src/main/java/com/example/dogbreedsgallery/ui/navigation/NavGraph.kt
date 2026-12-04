package com.example.dogbreedsgallery.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.dogbreedsgallery.di.AppDependencies
import com.example.dogbreedsgallery.ui.screens.BreedDetailScreen
import com.example.dogbreedsgallery.ui.screens.BreedDetailViewModel
import com.example.dogbreedsgallery.ui.screens.BreedsScreen
import com.example.dogbreedsgallery.ui.screens.BreedsViewModel
import com.example.dogbreedsgallery.ui.screens.FavoritesScreen
import com.example.dogbreedsgallery.ui.screens.FavoritesViewModel


object Routes {
    const val BREEDS = "breeds"
    const val DETAIL = "detail/{breedId}"
    const val FAVORITES = "favorites"

    fun detail(breedId: Int) = "detail/$breedId"
}

@Composable
fun DogBreedsNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val repository = remember { AppDependencies.getRepository(context) }

    NavHost(
        navController = navController,
        startDestination = Routes.BREEDS,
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