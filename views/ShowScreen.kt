package views

import controllers.ShowController
import models.Movie
import models.Screen
import models.SeatSnapShot
import models.Show
import models.Theater
import models.enumerations.SeatTypes
import java.util.TreeMap

class ShowScreen(
    private val showController: ShowController
) {

    fun selectShow(movie: Movie, theater: Theater, screen: Screen): Show? {

        val shows = showController.getShows(movie.movieId, theater.theaterId, screen.screenId)

        if(shows.isEmpty()) {
            println("No shows available")
            return null
        }

        do {

            ConsoleView.printHeader("Choose Show")

            shows.forEachIndexed { index, show ->
                println("${index+1}) ${show.showDateAndTime}")
            }

            println("0) Back")
            print("Enter your choice: ")

            val choice = readln().trim().toIntOrNull()

            when (choice) {
                0, -1 -> return null
            }

            if (choice != null && choice in 1..shows.size) {
                return shows[choice - 1]
            } else {
                ConsoleView.printInvalidOptions()
            }

        } while (true)
    }

    fun selectSeats(
        screen: Screen,
        show: Show
    ): List<SeatSnapShot>? {

        do {
            displaySeats(screen, show)

            print("\nEnter seat labels (A1,A2) or 0 to back or -1 to menu: ")
            val input = readln().trim().uppercase()

            when (input) {
                "0", "-1" -> return null
            }

            val requestedSeats =
                input.split(",")
                    .map { it.trim() }
                    .filter { it.isNotEmpty() }
                    .toSet()

            val invalidSeats =
            showController.getInvalidSeats(requestedSeats, screen)

            if (invalidSeats.isNotEmpty()) {
                println("Invalid Seats: ${invalidSeats.joinToString(", ")}")
                continue
            }

            val bookedSeats =
                showController.getAlreadyBookedSeats(requestedSeats, show)

            if (bookedSeats.isNotEmpty()) {
                println("Already booked Seats: ${bookedSeats.joinToString(", ")}")
                continue
            }

            return showController.createSeatSnapShots(
                requestedSeats,
                screen,
                show
            )

        } while (true)

    }

    private fun displaySeats(screen: Screen, show: Show) {
        ConsoleView.printHeader("Select Seat")
        println("\nSeat map (X = booked, O = available)")
        println("Legend: (P)=Premium (C)=Classic (E)=Economy\n")

        val rows = TreeMap<String, MutableList<String>>()

        val labels = screen.seatTypeMap.keys.sorted()

        for (label in labels) {
            val row = label.replace(Regex("\\d+$"), "")
            rows.computeIfAbsent(row) { mutableListOf() }.add(label)
        }

        for ((row, seats) in rows) {
            print("$row -> ")

            for (label in seats) {
                val seatType = screen.seatTypeMap[label]
                val isBooked = show.seats[label] != null

                val typeChar = when (seatType) {
                    SeatTypes.PREMIUM -> "P"
                    SeatTypes.CLASSIC -> "C"
                    SeatTypes.ECONOMY -> "E"
                    null -> "?"
                }

                val mark = if (isBooked) "X" else "O"
                print("$label($typeChar)$mark ")
            }
            println("\n")
        }
    }
}