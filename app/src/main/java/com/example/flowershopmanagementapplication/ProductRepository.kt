package com.example.flowershopmanagementapplication

import kotlinx.coroutines.flow.Flow

class ProductRepository (private val productDao: ProductDao) {
    val allProducts:
            Flow<List<Product>> = productDao.getAllProducts()

    suspend fun insert(product: Product) {
        productDao.insertProduct(product)
    }
    suspend fun update(product: Product) {
        productDao.updateProduct(product)
    }
    suspend fun delete(productId: Int) {
        productDao.deleteProduct(productId)
    }
    suspend fun getProductById(productId: Int): Product? {
        return productDao.getProductById(productId)
    }
    }
