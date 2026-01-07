package services.interfaces

import models.Movie
import models.enumerations.Genre

interface MovieService {
    suspend fun getAllMovies(): List<Movie>

    fun getMovieById(movieId: String): Movie?

    suspend fun searchMovieByName(movieName: String): List<Movie>

    fun getMoviesForTheater(movieIds: MutableSet<String>): MutableList<Movie>

    suspend fun getMoviesForGenre(chosenGenre: Genre): List<Movie>
}