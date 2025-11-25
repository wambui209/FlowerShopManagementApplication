package com.example.flowershopmanagementapplication

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface UserDao {
    // Inserts a new user
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: User): Long

    //Query for login
    @Query("SELECT * FROM users WHERE Email_Address = :email AND Password = :passwordHash LIMIT 1")
    suspend fun loginUser(email: String, passwordHash: String): User?
    fun getUserByEmail(email: String): com.example.flowershopmanagementapplication.User?
}