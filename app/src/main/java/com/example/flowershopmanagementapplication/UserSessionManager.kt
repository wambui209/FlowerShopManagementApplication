package com.example.flowershopmanagementapplication

object UserSessionManager {
    var currentUser: User? = null

    fun login(user: User) {
        currentUser = user
    }

    fun logout() {
        currentUser = null
    }

    fun isAdmin(): Boolean {
        return currentUser?.userType == "Administrator"
    }

    fun isLoggedIn(): Boolean {
        return currentUser != null
    }
}
