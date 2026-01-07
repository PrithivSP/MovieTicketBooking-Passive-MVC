package controllers

import models.Screen
import models.SeatSnapShot
import models.Show
import models.enumerations.SeatTypes
import services.interfaces.ShowService

class ShowController(
    private val showService: ShowService
) {

    fun getShows(movieId: String, theaterId: String, screenId: String): List<Show> {
        return showService.getShowsForMovieTheaterScreen(movieId, theaterId, screenId)
    }

    fun getInvalidSeats(requestedSeats: Set<String>, screen: Screen): MutableSet<String> {
        return showService.getInvalidSeats(requestedSeats, screen)
    }

    fun getAlreadyBookedSeats(requestedSeats: Set<String>, show: Show): MutableSet<String> {
        return showService.getAlreadyBookedSeats(requestedSeats, show)
    }

    fun createSeatSnapShots(requestedSeats: Set<String>,
                            screen: Screen,
                            show: Show): MutableList<SeatSnapShot> {
        val seatSnapShots = mutableListOf<SeatSnapShot>()

        for (seatLabel in requestedSeats) {

            val seatType: SeatTypes =
                screen.seatTypeMap[seatLabel]
                    ?: continue   // safety, though already validated in View

            val seatPrice: Double = when (seatType) {
                SeatTypes.PREMIUM -> show.priceOfPremiumSeat
                SeatTypes.CLASSIC -> show.priceOfClassicSeat
                SeatTypes.ECONOMY -> show.priceOfEconomySeat
            }

            seatSnapShots.add(
                SeatSnapShot(
                    seatLabel = seatLabel,
                    seatType = seatType,
                    seatPrice = seatPrice
                )
            )
        }

        return seatSnapShots
    }
}