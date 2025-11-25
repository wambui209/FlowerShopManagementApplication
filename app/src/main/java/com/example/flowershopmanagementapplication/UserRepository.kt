package com.example.flowershopmanagementapplication

class UserRepository(private val userDao: UserDao) {

    suspend fun login(email: String, passwordHash: String): User? {
        return userDao.loginUser(email, passwordHash)
    }


    suspend fun registerUser(user: User) : Long{
        return userDao.insertUser(user)
    }

    suspend fun getUserByEmail(email: String): User? {
        return userDao.getUserByEmail(email)
    }
}