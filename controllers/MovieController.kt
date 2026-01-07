package controllers

import models.Movie
import services.interfaces.MovieService

class MovieController(
    private val movieService: MovieService
) {
    suspend fun getAllMovies(): List<Movie> {
        return movieService.getAllMovies()
    }

    suspend fun searchMovieByName(movieName: String): List<Movie> {
        return movieService.searchMovieByName(movieName)
    }

}