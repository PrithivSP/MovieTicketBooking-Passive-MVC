package daos.interfaces

import models.User

interface UserDAO {

    suspend fun addUser(user: User)

    fun getUserById(userId: String): User?
    fun getUserByPhoneNumber(phoneNumber: String): User?
    suspend fun getUserByEmailId(email: String): User?


    suspend fun isEmailAvailable(email: String):Boolean
    fun isPhoneNumberAvailable(phoneNumber: String): Boolean
}