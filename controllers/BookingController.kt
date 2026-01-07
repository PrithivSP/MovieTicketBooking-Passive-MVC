package controllers

import models.Booking
import models.Movie
import models.Screen
import models.SeatSnapShot
import models.Show
import models.Theater
import models.enumerations.BookingStatus
import services.interfaces.BookingService
import java.time.LocalDateTime

class BookingController(
    private val bookingService: BookingService
) {
    fun createBooking(
        userId: String,
        movie: Movie,
        theater: Theater,
        screen: Screen,
        show: Show,
        seats: List<SeatSnapShot>,
        totalPrice: Double
    ): Booking {
       return bookingService.creatingBooking(userId, movie.movieId, theater.theaterId, screen.screenId, show.showId, seats, mutableListOf(), BookingStatus.BOOKED, totalPrice,
           LocalDateTime.now(), null)
    }
}