package views

import controllers.BookingController
import models.Movie
import models.Screen
import models.SeatSnapShot
import models.Show
import models.Theater

class BookingScreen(
    private val bookingController: BookingController
) {

    fun confirmAndBook(
        movie: Movie,
        theater: Theater,
        screen: Screen,
        show: Show,
        seats: List<SeatSnapShot>
    ) {
        val totalPrice = seats.sumOf { it.seatPrice }

        println("\nBooking Summary")

        seats.forEach {
            println("${it.seatLabel} | ${it.seatType} | ₹${"%.2f".format(it.seatPrice)}")
        }

        println("\nTotal: ₹${"%.2f".format(totalPrice)}")

        print("Confirm booking (y/n): ")
        val confirm = readln().trim()

        if (!confirm.equals("y", true)) return

        val userId = Session.currentUser?.userId ?: return

        bookingController.createBooking(
            userId,
            movie,
            theater,
            screen,
            show,
            seats,
            totalPrice
        )

        println("Booking successful!")
    }

}