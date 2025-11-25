package com.example.flowershopmanagementapplication

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface OrderDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrder(order: Order): Long

    @Update
    suspend fun updateOrder(order: Order)

    @Query("SELECT * FROM orders ORDER BY Status ASC, Created_At DESC")
    fun getAllOrders(): Flow<List<Order>>

    @Query("SELECT * FROM orders WHERE User_ID = :userId ORDER BY Created_At DESC")
    fun getUserOrders(userId: Int): Flow<List<Order>>

    @Query("SELECT * FROM orders WHERE Order_ID = :orderId")
    suspend fun getOrderById(orderId: Int): Order?
}
