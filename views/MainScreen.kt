package views

class MainScreen(
    private val browsingScreen: BrowsingScreen
) {

    fun userMenu() {
        do {
            ConsoleView.printHeader("USER MENU")
            println("1. Browse movies")
            println("2. Search movies")
            println("0. Exit")

            print("Enter your choice: ")
            val choice = readln().trim().toIntOrNull()
            when(choice) {
                1 -> browsingScreen.browseAllMovies()
                2 -> browsingScreen.searchMovies()
                0, -1 -> {
                    Session.logout()
                    println("Logged out successfully")
                    return
                }
                else -> println("Invalid option. Please try again")
            }

        } while (Session.isLoggedIn())
    }

}