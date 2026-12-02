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
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.dogbreedsgallery.data.model.BreedEntity
import com.example.dogbreedsgallery.ui.components.BreedCard
import com.example.dogbreedsgallery.ui.theme.DogBreedsGalleryTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DogBreedsGalleryTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BreedCard(
                        breed = BreedEntity(
                            id=1,
                            name="Порода 1",
                            temperament="Темперамент 1",
                            origin="",
                            lifeSpan="",
                            description="",
                            imageUrl="",
                            isFavorite=false
                        ),
                        onClick = {},
                        onFavoriteClick = {},
                        Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    DogBreedsGalleryTheme {
    }
}