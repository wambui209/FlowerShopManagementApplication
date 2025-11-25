package com.example.flowershopmanagementapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ClientHomeActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_client_home)

        val btnBrowseProducts = findViewById<Button>(R.id.btn_browse_products)
        val btnViewOrders = findViewById<Button>(R.id.btn_view_orders)
        val btnLogout = findViewById<Button>(R.id.btn_logout) // Assuming you add this to the layout

        // 1. Navigate to the Product List (Shopping Screen)
        btnBrowseProducts.setOnClickListener {

        }

        // 2. Navigate to the Client's Order History
        btnViewOrders.setOnClickListener {

            // startActivity(Intent(this, ClientOrderHistoryActivity::class.java))
        }

        // 3. Handle Logout
        btnLogout.setOnClickListener {

            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}