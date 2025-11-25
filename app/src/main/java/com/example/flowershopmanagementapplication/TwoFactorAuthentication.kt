package com.example.flowershopmanagementapplication

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "2fa")
data class TwoFactorAuthentication (
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "2FA_ID")
    val twoFaId: Int = 0,

    @ColumnInfo(name = "OTP")
    val otp: String,

    @ColumnInfo(name = "Created_At")
    val createdAt: String,

    @ColumnInfo(name = "Expiry_Time")
    val expiryTime: String,

    @ColumnInfo(name = "Status")
    val status: String
)
