package com.example.flowershopmanagementapplication

import android.content.Context
import androidx.room.Database
import androidx.room.Index
import androidx.room.Room
import androidx.room.RoomDatabase


@Database(entities = [User::class, Product::class,Order::class, TwoFactorAuthentication::class], version = 4, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun productDao(): ProductDao
    abstract fun orderDao(): OrderDao
    abstract fun twoFactorAuthenticationDao(): TwoFactorAuthenticationDao
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "flower_shop_db"
                ).addCallback(DatabaseCallack(context))
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
