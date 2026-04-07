package com.plesko.movie_catalog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.plesko.movie_catalog.model.Movie
import com.plesko.movie_catalog.ui.theme.Movie_CatalogTheme
import com.plesko.movie_catalog.data.Datasource
import com.plesko.movie_catalog.R
import androidx.compose.material3.Surface

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Movie_CatalogTheme {
                @Composable
                fun MovieCard(movie: Movie, modifier: Modifier = Modifier) {
                    Card(modifier = Modifier) {
                        Column {
                            Image(
                                painter = painterResource(movie.imageResourceId),
                                contentDescription = stringResource(movie.titleResourceId),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(450.dp),
                                contentScale = ContentScale.Crop
                            )
                            Text(
                                text = stringResource(movie.titleResourceId),
                                modifier = Modifier.padding(16.dp),
                                style = MaterialTheme.typography.headlineSmall
                            )
                            Text(
                                text = stringResource(movie.descriptionResourceId),
                                modifier = Modifier.padding(start=16.dp, end=16.dp, bottom = 16.dp),
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
                @Composable
                fun MovieList(movieList: List<Movie>, modifier: Modifier = Modifier) {
                    LazyColumn(modifier = modifier) {
                        items(movieList) { movie ->
                            MovieCard(
                                movie = movie,
                                modifier = Modifier.padding(8.dp)
                            )
                        }
                    }
                }
                @Composable
                fun AnimeCatalogApp() {
                    MovieList(
                        movieList = Datasource().loadMovieList()
                    )
                }
                Movie_CatalogTheme() {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        AnimeCatalogApp()
                    }
                }
                @Composable
                fun MovieCardPreview() {
                    Movie_CatalogTheme {
                        MovieCard(
                            Movie(
                                R.string.name_movie1,
                                R.string.movie_description1,
                                R.drawable.movie1
                            )
                        )
                    }
                }            }
        }
    }
}