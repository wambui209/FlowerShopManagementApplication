package com.example.flowershopmanagementapplication

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders")
data class Order (
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "Order_ID")
    val orderId: Int = 0,

    @ColumnInfo(name = "User_ID")
    val userId: Int,

    // Stores a JSON or delimited string of Product IDs and quantities for simplicity
    @ColumnInfo(name = "Product_ID")
    val productDetails: String,

    @ColumnInfo(name = "Total_Price")
    val totalPrice: String,

    @ColumnInfo(name = "Quantity")
    val totalQuantity: String,

    @ColumnInfo(name = "Created_At")
    val createdAt: String, // Use String for DATE(NOW()) format

    @ColumnInfo(name = "Status")
    val status: String

)
