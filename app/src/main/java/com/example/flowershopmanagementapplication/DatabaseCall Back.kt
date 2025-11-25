package com.example.flowershopmanagementapplication

import android.content.Context
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class DatabaseCallBack(private val context: Context) : RoomDatabase.Callback() {
    override fun onCreate(db: SupportSQLiteDatabase) {
        super.onCreate(db)
        CoroutineScope(Dispatchers.IO).launch {

            populateDatabase(AppDatabase.getDatabase(context).userDao())
        }
    }
    private suspend fun populateDatabase(userDao: UserDao)
    val adminUser = User(
        fullName  = "Ashley",
        phone_Number = "+254712345678",
        emailAddress = "wambuinjuguini06@gmail.com",
        passwordHash = "6d45e41203c9657b01b65e94b29431e7",
        userType = "Administrator"
    )
    userDao.insertUsser(adminUser)
}
}