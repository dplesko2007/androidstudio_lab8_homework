package com.plesko.movie_catalog.data

import com.plesko.movie_catalog.model.Movie
import com.plesko.movie_catalog.R

class Datasource {
    fun loadMovieList(): List<Movie> {
        return listOf(
            Movie(R.string.name_movie1,
                R.string.movie_description1,
                R.drawable.movie1),
            Movie(R.string.name_movie2,
                R.string.movie_description2,
                R.drawable.movie2),
            Movie(R.string.name_movie3,
                R.string.movie_description3,
                R.drawable.movie3),
            Movie(R.string.name_movie4,
                R.string.movie_description4,
                R.drawable.movie4),
            Movie(R.string.name_movie5,
                R.string.movie_description5,
                R.drawable.movie5),
            Movie(R.string.name_movie6,
                R.string.movie_description6,
                R.drawable.movie6),
            Movie(R.string.name_movie7,
                R.string.movie_description7,
                R.drawable.movie7),
            Movie(R.string.name_movie8,
                R.string.movie_description8,
                R.drawable.movie8),
            Movie(R.string.name_movie9,
                R.string.movie_description9,
                R.drawable.movie9),
            Movie(R.string.name_movie10,
                R.string.movie_description10,
                R.drawable.movie10),
        )
    }
}
