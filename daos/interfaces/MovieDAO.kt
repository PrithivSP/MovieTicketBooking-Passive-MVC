package daos.interfaces

import models.Movie

interface MovieDAO {

    suspend fun getAllMovies(): List<Movie>
    fun getMovieById(movieId: String): Movie?

}