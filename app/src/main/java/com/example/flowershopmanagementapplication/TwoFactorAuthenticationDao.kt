package com.example.flowershopmanagementapplication

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface TwoFactorAuthenticationDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert2FA(auth: TwoFactorAuthentication): Long

    @Query("SELECT * FROM 2fa WHERE OTP = :otp AND Status = 'Active' ORDER BY Expiry_Time DESC LIMIT 1")
    suspend fun getActiveOTP(otp: String): TwoFactorAuthentication?

    @Query("UPDATE 2fa SET Status = :status WHERE 2FA_ID = :id")
    suspend fun updateOTPStatus(id: Int, status: String)
}