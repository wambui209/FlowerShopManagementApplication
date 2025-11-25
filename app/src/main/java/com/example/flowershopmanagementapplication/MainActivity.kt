package com.example.flowershopmanagementapplication

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_main)
        routeUser()
        finish()
        }

    private fun routeUser() {
        if (!UserSessionManager.isLoggedIn()) {
            startActivity(Intent(this, LoginActivity::class.java))
    } else {
            val intent = if (UserSessionManager.isAdmin()) {
                Intent(this, AdminDashboardActivity::class.java)
            } else {
                Intent(this, ClientHomeActivity::class.java)
            }
            startActivity(intent)

        }
}
}