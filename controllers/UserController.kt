package controllers

import services.interfaces.UserService

class UserController(
    private val userService: UserService
) {
    suspend fun handleLogin(
        userEmail: String,
        userPassword: String
    ): Boolean {
        val result = userService.loginWithEmailId(userEmail, userPassword)
        if (result != null) {
            Session.currentUser = result
            return true
        }
        return false
    }

    suspend fun handleSignUp(
        userName: String,
        userEmail: String,
        userPhoneNumber: String,
        userAge: Byte,
        userLocation: String,
        userPassword: String
    ) {
        userService.createUser(userName, userEmail, userPhoneNumber, userAge, userLocation, userPassword)
    }
}