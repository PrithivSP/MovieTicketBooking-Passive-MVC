package controllers

import models.Screen
import models.Theater
import services.interfaces.TheaterService

class TheaterController(
    private val theaterService: TheaterService
) {

    suspend fun getTheatersForMovieAndLocation(movieId: String, userLocation: String): List<Theater> {
        return theaterService.getTheatersByMovieIdAndUserLocation(movieId, userLocation)
    }

    fun getScreensForMovieAndTheater(movieId: String, theaterId: String): List<Screen> {
        return theaterService.getScreensForMovieAndTheater(movieId, theaterId)
    }
}