package daos

import daos.interfaces.MovieDAO
import kotlinx.coroutines.delay
import models.Movie

class MovieDAOImpl(): MovieDAO {
    override suspend fun getAllMovies(): List<Movie> {
        delay(5000)
        return DataStore.movies.values.toList()
    }

    override fun getMovieById(movieId: String): Movie? {
        return DataStore.movies.get(movieId)
    }

}