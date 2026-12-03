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
import androidx.navigation.compose.rememberNavController
import com.example.dogbreedsgallery.data.model.BreedEntity
import com.example.dogbreedsgallery.di.AppDependencies
import com.example.dogbreedsgallery.ui.components.BreedCard
import com.example.dogbreedsgallery.ui.screens.BreedsScreen
import com.example.dogbreedsgallery.ui.screens.BreedsViewModel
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
    val context = LocalContext.current
    val repository = remember { AppDependencies.getRepository(context) }
    val navController = rememberNavController()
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

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    DogBreedsGalleryTheme {
    }
}