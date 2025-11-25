package com.example.flowershopmanagementapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.flowershopmanagementapplication.Product
import com.example.flowershopmanagementapplication.ProductRepository

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductViewModel(private val repository: ProductRepository) : ViewModel() {

    // Expose the list of products for the Admin to observe
    val allProducts = repository.allProducts

    // State to hold the result of an operation
    private val _operationStatus = MutableStateFlow<String?>(null)
    val operationStatus: StateFlow<String?> = _operationStatus.asStateFlow()

    fun addProduct(name: String, description: String, quantity: String, price: Double, image: String? = null) {

        if (name.isBlank() || price <= 0) {
            _operationStatus.value = "Error: Name and price are required."
            return
        }

        // ⬅️ START of viewModelScope.launch block is moved INSIDE the function
        viewModelScope.launch {
            try {
                val newProduct = Product(
                    name = name,
                    description = description,
                    quantity = quantity,
                    price = price,
                    image = image
                )
                repository.insert(newProduct)
                _operationStatus.value = "Product '$name' added successfully."
            } catch (e: Exception) {
                _operationStatus.value = "Error adding product: ${e.localizedMessage}"
            }
        }
    } // ⬅️ END of addProduct function

    fun updateProduct(product: Product) { // ⬅️ Function moved INSIDE the class
        viewModelScope.launch {
            try {
                repository.update(product)
                _operationStatus.value = "Product ID ${product.productId} updated successfully."
            } catch (e: Exception) {
                _operationStatus.value = "Error updating product: ${e.localizedMessage}"
            }
        }
    }

    fun deleteProduct(productId: Int) { // ⬅️ Function moved INSIDE the class
        viewModelScope.launch {
            try {
                repository.delete(productId)
                _operationStatus.value = "Product ID $productId deleted successfully."
            } catch (e: Exception) {
                // ⬅️ Fixed error: Removed invalid local variable shadowing
                _operationStatus.value = "Error deleting product: ${e.localizedMessage}"
            }
        }
    }

    // Call this after showing a status message
    fun clearStatus() { // ⬅️ Function moved INSIDE the class
        _operationStatus.value = null
    }
}