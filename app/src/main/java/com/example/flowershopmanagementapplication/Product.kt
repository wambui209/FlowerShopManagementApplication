package com.example.flowershopmanagementapplication

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "product")
data class Product (
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "Product_ID")
    val productId: Int = 0,

    @ColumnInfo(name = "Name")
    val name: String,

    @ColumnInfo(name = "Description")
    val description: String,

    // Stored as TEXT in SQL, using String for flexibility in Kotlin
    @ColumnInfo(name = "Quantity")
    val quantity: String,

    @ColumnInfo(name = "Price")
    val price: Double,

    @ColumnInfo(name = "Image")
    val image: String? = null

)
