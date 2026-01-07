package views

class BrowsingScreen(
    private val movieScreen: MovieScreen,
    private val theaterScreen: TheaterScreen,
    private val showScreen: ShowScreen,
    private val bookingScreen: BookingScreen
) {

    fun browseAllMovies() {
        val movie = movieScreen.selectMovieFromAll() ?: return
        val theater = theaterScreen.selectTheaterForMovie(movie) ?: return
        val screen = theaterScreen.selectScreen(movie, theater) ?: return
        val show = showScreen.selectShow(movie, theater, screen) ?: return
        val seats = showScreen.selectSeats(screen, show) ?: return

        bookingScreen.confirmAndBook(movie, theater, screen, show, seats)
    }

    fun searchMovies() {
        val movie = movieScreen.searchMovie() ?: return
        val theater = theaterScreen.selectTheaterForMovie(movie) ?: return
        val screen = theaterScreen.selectScreen(movie, theater) ?: return
        val show = showScreen.selectShow(movie, theater, screen) ?: return
        val seats = showScreen.selectSeats(screen, show) ?: return

        bookingScreen.confirmAndBook(movie, theater, screen, show, seats)
    }




}