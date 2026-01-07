package views

import controllers.TheaterController
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import models.Movie
import models.Screen
import models.Theater

class TheaterScreen(
    private val theaterController: TheaterController
) {

    fun selectTheaterForMovie(movie: Movie): Theater? {

        val userLocation = Session.currentUser?.userLocation ?: return null

        var theaters: List<Theater> = emptyList()

        runBlocking {
            val fetchTheaters = async(Dispatchers.IO) {
                theaterController.getTheatersForMovieAndLocation(movie.movieId, userLocation)
            }

            val loadingJob = launch {
                ConsoleView.showLoader("Loading Theaters",fetchTheaters)
            }

            theaters = fetchTheaters.await()
        }


        if (theaters.isEmpty()) {
            println("\nNo theaters found for \"${movie.movieName}\"")
            return null
        }

        val pageSize = 5
        var currentPage = 0
        val totalPages = (theaters.size + pageSize - 1) / pageSize

        while (true) {

            ConsoleView.printHeader("Choose Theater (Page ${currentPage + 1}/$totalPages)")

            val start = currentPage * pageSize
            val end = minOf(start + pageSize, theaters.size)
            val pageTheaters = theaters.subList(start, end)


            println(THEATER_TABLE_BORDER)
            println(
                String.format(
                    THEATER_TABLE_HEADER_FORMAT,
                    "S.no",
                    "Theater Name",
                    "Address",
                    "City"
                )
            )
            println(THEATER_TABLE_BORDER)
            pageTheaters.forEachIndexed { index, theater ->
                val serialNo = start + index + 1

                var name = theater.theaterName
                if (name.length > 25) name = name.take(22) + "..."

                var address = theater.theaterAddress
                if (address.length > 30) address = address.take(27) + "..."

                println(
                    String.format(
                        THEATER_TABLE_ROW_FORMAT,
                        serialNo,
                        name,
                        address,
                        theater.theaterCity
                    )
                )
            }
            println(THEATER_TABLE_BORDER)

            print("\nOptions: ")
            if (currentPage > 0) print(" p) previous page | ")
            if (currentPage < totalPages - 1) print(" n) next page | ")
            println("0) Back")

            print("Enter your choice: ")
            when (val choice = readln().trim().lowercase()) {

                "0", "-1" -> return null

                "n" -> if (currentPage < totalPages - 1) currentPage++

                "p" -> if (currentPage > 0) currentPage--

                else -> {
                    val theaterChoice = choice.toIntOrNull()
                    if (theaterChoice != null && theaterChoice in 1..theaters.size) {
                        return theaters[theaterChoice - 1]
                    } else {
                        ConsoleView.printInvalidOptions()
                    }
                }
            }
        }
    }


    fun selectScreen(movie: Movie, theater: Theater): Screen? {

        val screens =
            theaterController.getScreensForMovieAndTheater(movie.movieId, theater.theaterId)

        if (screens.isEmpty()) {
            println("No screens found for \"${theater.theaterName}\"")
            return null
        }

        while (true) {

            ConsoleView.printHeader("Choose Screen")

            screens.forEachIndexed { index, screen ->
                println("${index + 1}) ${screen.screenName}")
            }

            println("0) Back")
            print("Choose screen number: ")

            val choice = readln().trim().toIntOrNull()

            when (choice) {
                0, -1 -> return null
            }

            if (choice != null && choice in 1..screens.size) {
                return screens[choice - 1]
            }

            ConsoleView.printInvalidOptions()
        }
    }

}
