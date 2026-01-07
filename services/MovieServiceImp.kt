package services

import daos.interfaces.MovieDAO
import models.Movie
import models.enumerations.Genre
import services.interfaces.MovieService


class MovieServiceImp(val movieDAO: MovieDAO): MovieService {
    override suspend fun getAllMovies(): List<Movie> {
        return movieDAO.getAllMovies()
    }

    override fun getMovieById(movieId: String): Movie? {
        return movieDAO.getMovieById(movieId)
    }

    override suspend fun searchMovieByName(movieName: String): List<Movie> {
        val key = movieName.trim()
        return movieDAO.getAllMovies()
            .filter { it.movieName.contains(key, ignoreCase = true) }
            .toList()
    }

    override fun getMoviesForTheater(movieIds: MutableSet<String>): MutableList<Movie> {
        val movieList = mutableListOf<Movie>()

        movieIds.forEach { id ->
            movieDAO.getMovieById(id)?.let {
                movieList.add(it)
            }
        }

        return movieList
    }

    override suspend fun getMoviesForGenre(chosenGenre: Genre): List<Movie> {
        val movieList = mutableListOf<Movie>()

        movieDAO.getAllMovies().forEach { movie ->
            if(movie.movieGenres.contains(chosenGenre)) movieList.add(movie)
        }

        return movieList
    }
}