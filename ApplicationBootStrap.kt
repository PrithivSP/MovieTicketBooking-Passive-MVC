import controllers.BookingController
import controllers.MovieController
import controllers.ShowController
import controllers.TheaterController
import controllers.UserController
import daos.BookingDAOImp
import daos.MovieDAOImpl
import daos.ShowDAOImp
import daos.TheaterDAOImp
import daos.UserDAOImp
import daos.interfaces.BookingDAO
import daos.interfaces.MovieDAO
import daos.interfaces.ShowDAO
import daos.interfaces.TheaterDAO
import daos.interfaces.UserDAO
import services.BookingServiceImp
import services.MovieServiceImp
import services.ShowServiceImp
import services.TheaterServiceImp
import services.UserServiceImp
import services.interfaces.BookingService
import services.interfaces.MovieService
import services.interfaces.ShowService
import services.interfaces.TheaterService
import services.interfaces.UserService
import views.AuthScreen
import views.BookingScreen
import views.BrowsingScreen
import views.MainScreen
import views.MovieScreen
import views.ShowScreen
import views.TheaterScreen

class ApplicationBootStrap {

    //daos
    val userDAO: UserDAO = UserDAOImp()
    val movieDAO: MovieDAO = MovieDAOImpl()
    val theaterDAO: TheaterDAO = TheaterDAOImp()
    val showDAO: ShowDAO = ShowDAOImp()
    val bookingDAO: BookingDAO = BookingDAOImp()

    // service
    private val userService: UserService = UserServiceImp(userDAO, bookingDAO)
    private val movieService: MovieService = MovieServiceImp(movieDAO)
    private val theaterService: TheaterService = TheaterServiceImp(theaterDAO, showDAO)
    private val showService: ShowService = ShowServiceImp(showDAO)
    private val bookingService: BookingService = BookingServiceImp(userDAO, bookingDAO, movieService, theaterService, showService)

    // controller
    val userController: UserController = UserController(userService)
    val movieController: MovieController = MovieController(movieService)
    val theaterController: TheaterController = TheaterController(theaterService)
    val showController: ShowController = ShowController(showService)
    val bookingController: BookingController = BookingController(bookingService)

    //screens
    val authScreen = AuthScreen(userController)
    val movieScreen: MovieScreen = MovieScreen(movieController)
    val theaterScreen: TheaterScreen = TheaterScreen(theaterController)
    val showScreen: ShowScreen =  ShowScreen(showController)
    val bookingScreen: BookingScreen = BookingScreen(bookingController)
    val browsingScreen: BrowsingScreen = BrowsingScreen(movieScreen, theaterScreen, showScreen, bookingScreen)

    fun run() {

        val authScreen = AuthScreen(userController)
        val mainScreen = MainScreen(browsingScreen)

        start(authScreen, mainScreen)
    }

    fun start(authScreen: AuthScreen, mainScreen: MainScreen) {

        while (true) {
            if(Session.currentUser == null) {
                authScreen.welComeScreen()
                continue
            }
            println("You have logged in as ${Session.currentUser?.userName}")
            mainScreen.userMenu()
        }

    }
}