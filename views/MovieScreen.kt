package views

import controllers.MovieController
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import models.Movie


class MovieScreen(
    private val movieController: MovieController
) {

    fun selectMovieFromAll(): Movie? {

        var movies:  List<Movie> = emptyList()

        runBlocking {
            val fetchMovies = async(Dispatchers.IO) {
                movieController.getAllMovies()
            }

            val loadingJob = launch {
                ConsoleView.showLoader("Loading Movies", fetchMovies)
            }

            movies = fetchMovies.await()
//            loadingJob.cancel()

        }


        if (movies.isEmpty()) {
            println("\nNo movies available right now. Please try later")
            return null
        }

        var currentPage = 0
        val totalPages = (movies.size + MOVIE_TABLE_PER_ROW_SIZE - 1) / MOVIE_TABLE_PER_ROW_SIZE

        do {

            ConsoleView.printHeader("Browse Movies (Page: ${currentPage + 1}/$totalPages)")

            val start = currentPage * MOVIE_TABLE_PER_ROW_SIZE
            val end = minOf(start + MOVIE_TABLE_PER_ROW_SIZE, movies.size)
            val pageMovies = movies.subList(start, end)
            println(MOVIE_TABLE_BORDER)
            println(
                String.format(
                    MOVIE_TABLE_HEADER_FORMAT,
                    "S.no",
                    "Movie Name",
                    "Genres",
                    "Duration",
                    "Language",
                    "Movie Type"
                )
            )
            println(MOVIE_TABLE_BORDER)

            pageMovies.forEachIndexed { index, movie ->
                val serialNo = start + index + 1
                var movieName = movie.movieName
                if(movieName.length > 27) {
                    movieName = movieName.take(27) + "..."
                }
                var genreString = movie.getPrintableGenres()
                if(genreString.length > 15) {
                    genreString = genreString.take(12) + "..."
                }
                println(
                    String.format(
                        MOVIE_TABLE_ROW_FORMAT,
                        serialNo,
                        movieName,
                        genreString,
                        movie.movieDuration,
                        movie.movieLanguage,
                        movie.movieType.type
                    )
                )
            }
            println(MOVIE_TABLE_BORDER)

            print("\nOptions:")
            if(currentPage > 0) print(" p) previous page | ")
            if(currentPage < totalPages - 1) print(" n) next page | ")
            println("0) Back")

            print("\nEnter your movie choice: ")
            when(val choice = readln().trim().lowercase()) {
                "0", "-1" -> return null
                "n" -> {
                    if(currentPage < totalPages - 1) currentPage++
                }
                "p" -> {
                    if(currentPage > 0) currentPage--
                }
                else -> {
                    val movieChoice = choice.toIntOrNull()
                    if (movieChoice != null && movieChoice in 1..movies.size) {
                        val selectedMovie = movies[movieChoice - 1]
                        showMovieDetails(selectedMovie)
                        return selectedMovie
                    } else {
                        ConsoleView.printInvalidOptions()
                    }
                }
            }

        } while (true)

    }

    private fun showMovieDetails(movie: Movie) {
        println("\nMovie name       : ${movie.movieName}")
        println("Certificate      : ${movie.movieEligibility}")
        println("Description      : ${movie.movieDescription}")
        println("Genre            : ${movie.getPrintableGenres()}")
        println("Language         : ${movie.movieLanguage}")
        println("Duration         : ${movie.movieDuration}")
        println("Movie Type       : ${movie.movieType}")

        if (movie is Movie.ThreeDMovie) {
            println("Deposit          : ₹${movie.glassDeposit}")
            println("Converted From 2D: ${if (movie.isConvertedFrom2D) "Yes" else "No"}")
            println("Motion Sickness  : ${if (movie.motionSicknessRisk) "Yes" else "No"}")
        }
    }

    fun searchMovie(): Movie? {
        do {
            ConsoleView.printHeader("Search Movie")

            print("\nEnter movie name to search (or 0 to go back): ")
            val movieName = readln()

            if(movieName == "0") return null

            var matchedMovies: List<Movie> = emptyList()

            runBlocking {
                val fetchMovies = async(Dispatchers.IO) {
                    movieController.searchMovieByName(movieName)
                }

                val loadingJob = launch {
                    ConsoleView.showLoader("Searching Movies", fetchMovies)
                }

                matchedMovies = fetchMovies.await()
            }

            if(matchedMovies.isEmpty()) {
                println("\nNo movies available right now. Please try later")
                continue
            }

            var currentPage = 0
            val totalPage = (matchedMovies.size + MOVIE_TABLE_PER_ROW_SIZE- 1) / MOVIE_TABLE_PER_ROW_SIZE

            do {
                println("\nSearch Result (Page ${currentPage+1}/$totalPage)")

                val start = currentPage * MOVIE_TABLE_PER_ROW_SIZE
                val end = minOf(start + MOVIE_TABLE_PER_ROW_SIZE, matchedMovies.size)
                val pageMovies = matchedMovies.subList(start, end)

                println(MOVIE_TABLE_BORDER)
                println(
                    String.format(
                        MOVIE_TABLE_HEADER_FORMAT,
                        "S.no",
                        "Movie Name",
                        "Genres",
                        "Duration",
                        "Language",
                        "Movie Type"
                    )
                )
                println(MOVIE_TABLE_BORDER)
                pageMovies.forEachIndexed { index, movie ->
                    val serialNo = start + index + 1
                    var movieName = movie.movieName
                    if(movieName.length > 27) {
                        movieName = movieName.take(27) + "..."
                    }
                    var genreString = movie.getPrintableGenres()
                    if(genreString.length > 15) {
                        genreString = genreString.take(12) + "..."
                    }
                    println(
                        String.format(
                            MOVIE_TABLE_ROW_FORMAT,
                            serialNo,
                            movieName,
                            genreString,
                            movie.movieDuration,
                            movie.movieLanguage,
                            movie.movieType.type
                        )
                    )
                }
                println(MOVIE_TABLE_BORDER)

                print("\nOptions:")
                if(currentPage > 0) print(" p) previous page | ")
                if(currentPage < MOVIE_TABLE_PER_ROW_SIZE - 1) print(" n) next page | ")
                println("0) Back")
                print("\nEnter your movie choice: ")
                when(val choice = readln().trim().lowercase()) {
                    "0", "-1" -> return null
                    "n" -> {
                        if(currentPage < MOVIE_TABLE_PER_ROW_SIZE - 1) currentPage++
                    }
                    "p" -> {
                        if(currentPage > 0) currentPage--
                    }
                    else -> {
                        val movieChoice = choice.toIntOrNull()
                        if (movieChoice != null && movieChoice in 1..matchedMovies.size) {
                            val selectedMovie = matchedMovies[movieChoice - 1]
                            showMovieDetails(selectedMovie)
                            return selectedMovie
                        } else {
                            ConsoleView.printInvalidOptions()
                        }
                    }
                }

            } while (true)

        } while (true)
    }
}
