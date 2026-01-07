package views

import controllers.UserController
import controllers.exceptions.AuthenticationException
import controllers.exceptions.ValidationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import utils.isValidAge
import utils.isValidEmailId
import utils.isValidPassword
import utils.isValidPhoneNumber

class AuthScreen(
    private val userController: UserController
) {
    fun welComeScreen() {
        ConsoleView.printHeader("Movie Ticket Booking App")
        println("1. Login")
        println("2. Register")
        print("Enter your choice: ")
        val choice = readln()
        var welcomeChoice= 0
        try {
            welcomeChoice = choice.toInt()
        } catch (e: NumberFormatException) {
            println("Invalid Input ${e.message.toString()}")
        }

        when(welcomeChoice) {
            1 -> loginScreen()
            2 -> signUpScreen()
            else -> {
                println("Invalid Option")
            }
        }
    }

    fun loginScreen() {
        ConsoleView.printHeader("Login Screen")
        do {
            print("Enter email id: ")
            val emailId = readln()

            if(!emailId.isValidEmailId()) {
                println("\nInvalid email format: $emailId\n")
                continue
            }

            print("Enter your password: ")
            val password = readln()

            try {
                runBlocking {
                    val createUser = async(Dispatchers.IO) {
                        userController.handleLogin(emailId, password)                    }

                    val loadingJob = launch {
                        ConsoleView.showLoader("Logging In", createUser)
                    }

                    createUser.await()
                }

                break
            } catch (_: AuthenticationException) {
                println("Invalid Email ID or Password")
                break
            }
        } while (true)
    }

    fun signUpScreen() {
        ConsoleView.printHeader("SignUp Screen")

        do {
            var name: String
            var age: Byte
            var emailId: String
            var phoneNumber: String
            var location: String
            var password: String

            // Name
            do {
                print("Enter your name: ")
                name = readln()
                if(name.isEmpty()) {
                    println("\nUser Name is required for further advancements...\n")
                    continue
                } else {
                    break
                }
            }while (true)

            // Age
            do {
                print("Enter your age: ")
                try {
                    age = readln().toByte()
                    if (!age.isValidAge()) {
                        println("Invalid age (age should be between 3 and 120)")
                        continue
                    }
                } catch (e: NumberFormatException) {
                    println("Invalid format: ${e.message.toString()}")
                    continue
                }
                break
            }while (true)

            // Email
            do {
                print("Enter your email: ")
                emailId =  readln()

                if(!emailId.isValidEmailId()) {
                    println("\nInvalid email format: $emailId\n")
                    continue
                } else {
                    break
                }
            } while (true)

            // phone number
            do {
                print("Enter your phone number: ")
                phoneNumber =  readln()

                if(!phoneNumber.isValidPhoneNumber()) {
                    println("\nInvalid email format: $phoneNumber\n")
                    continue
                } else {
                    break
                }
            } while (true)

            // user location
            do {
                print("Enter your location: ")
                location = readln()
                if(location.isEmpty()) {
                    println("\nUser Location is required for further advancements...\n")
                    continue
                } else {
                    break
                }
            }while (true)

            // password
            do {
                print("Enter your password: ")
                password = readln()
                if(!password.isValidPassword()) {
                    println("\nInvalid password format (should be minimum 8 characters): $password\n")
                    continue
                } else {
                    break
                }
            } while (true)

            try {
                runBlocking {
                    val createUser = async(Dispatchers.IO) {
                        userController.handleSignUp(name, emailId, phoneNumber, age, location, password)
                    }

                    val loadingJob = launch {
                        ConsoleView.showLoader("Creating User account", createUser)
                    }

                    createUser.await()
                }
            } catch (e: ValidationException) {
                println("Error during sign up: ${e.message.toString()}")
                continue
            }
            println("\nUser account is created successfully. Please login\n")
            break

        } while (true)
    }
}