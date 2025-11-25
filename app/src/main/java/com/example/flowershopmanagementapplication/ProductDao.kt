package com.example.flowershopmanagementapplication

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProduct(product: Product): Long

    @Update
    suspend fun updateProduct(product: Product)

    @Query("DELETE FROM product WHERE Product_ID = :productId")
    suspend fun deleteProduct(productId: Int)

    @Query("SELECT * FROM product ORDER BY Name ASC")
    fun getAllProducts(): Flow<List<Product>>

    @Query("SELECT * FROM product WHERE Product_ID = :id")
    suspend fun getProductById(id: Int): Product?
}
