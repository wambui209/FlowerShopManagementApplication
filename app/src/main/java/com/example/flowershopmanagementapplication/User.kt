package com.example.flowershopmanagementapplication

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User (
    // User_ID INT NOT NULL AUTO_INCREMENT
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "User_ID")
    val userId: Int = 0,

    //Fullname TEXT NOT NULL
    @ColumnInfo(name = "Fullname")
    val fullName: String,

    //Phone_number TEXT NOT NULL
    @ColumnInfo(name = "Phone_Number")
    val phone_Number: String,

    //Email_address TEXT NOT NULL
    @ColumnInfo(name = "Email_Address")
    val emailAddress: String,

    // Password TEXT NOT NULL
    @ColumnInfo(name = "Password")
    val passwordHash: String,

    // User_Type TEXT NOT NULL
    @ColumnInfo(name = "User_Type")
    val userType: String


)
